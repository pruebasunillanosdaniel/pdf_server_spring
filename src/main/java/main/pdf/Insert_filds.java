package main.pdf;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDMetadata;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.encryption.AccessPermission;
import org.apache.pdfbox.pdmodel.encryption.StandardProtectionPolicy;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDCheckBox;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.xmpbox.XMPMetadata;
import org.apache.xmpbox.schema.AdobePDFSchema;
import org.apache.xmpbox.schema.DublinCoreSchema;
import org.apache.xmpbox.schema.XMPBasicSchema;
import org.apache.xmpbox.xml.XmpSerializer;

import javax.xml.transform.TransformerException;

import minio_client.Cliente_minio;
import net.glxn.qrgen.core.image.ImageType;
import net.glxn.qrgen.javase.QRCode; 

public class Insert_filds {

	public static PDDocument Get_documeto_bytes(byte[] datos) throws IOException {
		return Loader.loadPDF(datos);
	}

	public <T> boolean Insertar_filds(String Nombre, String Templete, String bucket,
			HashMap<String, T> Mapa, String usuario) throws Throwable {

		try {
			//
			Cliente_minio cliente = new Cliente_minio();
			try (PDDocument doc1 = Loader.loadPDF(cliente.Get_data(Templete));) {

				PDAcroForm acroForm = doc1.getDocumentCatalog().getAcroForm(); 
				if (acroForm == null)
					throw new Exception("no hay forms  ");

				Mapa.forEach((key, value) -> {
					try {

						System.out.println(key);
						PDField par = acroForm.getField(key);
						if (par == null)
							return;

						if (value instanceof byte[]) {
							Save_image(doc1, key, par, (byte[]) value);
							return;
						}
						if (par instanceof PDCheckBox) {
							((PDCheckBox) par).check();
						}

						if (value instanceof String) {
							if (par instanceof PDTextField) {
								par.setValue((String) value);
							}
							return;
						}
					} catch (IOException e) {
						e.printStackTrace();
					}
				});

				HashMap<String, String> mapa = new HashMap<String, String>();
				mapa.put("usuario", usuario);
				mapa.put("Simag_entrada", new Date().toString());

				Insert_filds.Metadatos_externos(doc1, mapa);
				ByteArrayOutputStream salida = new ByteArrayOutputStream();

				doc1.save(salida);

				// doc1.save("/home/servidor/Escritorio/pruebapdf/nuevo.pdf");
				doc1.close();
				ByteArrayInputStream entrada = new ByteArrayInputStream(salida.toByteArray());
				cliente.Put_data(entrada, bucket, Nombre);

			} catch (IOException e) {

				System.err.println(e.getMessage());
				e.printStackTrace();
			}

		} catch (Exception e) {
			throw e;
		}

		return false;

	}


	public <T>  byte[] Insertar_filds_data(String Nombre, String Templete, String bucket,
			HashMap<String, T> Mapa, String usuario) throws Throwable {

		try {
			//
			Cliente_minio cliente = new Cliente_minio();
			try (PDDocument doc1 = Loader.loadPDF(cliente.Get_data(Templete));) {

				PDAcroForm acroForm = doc1.getDocumentCatalog().getAcroForm(); 
				if (acroForm == null)
					throw new Exception("no hay forms  ");

				Mapa.forEach((key, value) -> {
					try {

						System.out.println(key);
						PDField par = acroForm.getField(key);
						if (par == null)
							return;

						if (value instanceof byte[]) {
							Save_image(doc1, key, par, (byte[]) value);
							return;
						}
						if (par instanceof PDCheckBox) {
							((PDCheckBox) par).check();
						}

						if (value instanceof String) {
							if (par instanceof PDTextField) {
								par.setValue((String) value);
							}
							return;
						}
					} catch (IOException e) {
						e.printStackTrace();
					}
				});

				HashMap<String, String> mapa = new HashMap<String, String>();
				mapa.put("usuario", usuario);
				mapa.put("Simag_entrada", new Date().toString());

				Insert_filds.Metadatos_externos(doc1, mapa);
				ByteArrayOutputStream salida = new ByteArrayOutputStream();

				doc1.save(salida);

				// doc1.save("/home/servidor/Escritorio/pruebapdf/nuevo.pdf");
				byte[] salidab= salida.toByteArray();
				doc1.close();
				ByteArrayInputStream entrada = new ByteArrayInputStream(salidab);
				cliente.Put_data(entrada, bucket, Nombre);
				return salidab;
			} catch (IOException e) {

				System.err.println(e.getMessage());
				e.printStackTrace();
			}

		} catch (Exception e) {
			throw e;
		}

		return null;

	}





	public void Save_image(PDDocument doc, String nombre, PDField casilla, byte[] image) {
		COSDictionary diccionario_casilla = casilla.getCOSObject();
		COSArray Datos_rectangulo = (COSArray) diccionario_casilla.getDictionaryObject(COSName.RECT);
		PDRectangle rectangulo = new PDRectangle(Datos_rectangulo);

		float size = rectangulo.getHeight();
		float x = rectangulo.getLowerLeftX();
		float y = rectangulo.getLowerLeftY();

		// COSDictionary page_n = doc.getPage(0).getCOSObject();
		// COSArray page_n_array = (COSArray)
		// diccionario_casilla.getDictionaryObject(COSName.RECT);
		// PDRectangle page_rect = new PDRectangle(Datos_rectangulo);

		float yy = rectangulo.getLowerLeftY();
		int num_doc = doc.getNumberOfPages();

		System.out.println("tamaño y original " + y);
		int page = (int) Math.ceil((yy * num_doc) / y) - 1;

		try {
			PDImageXObject image_pdf = PDImageXObject.createFromByteArray(doc, image, nombre);
			PDPageContentStream contentStream = new PDPageContentStream(doc, doc.getPage(page),
					PDPageContentStream.AppendMode.APPEND, true);

			contentStream.drawImage(image_pdf, x, y, size, size);
			contentStream.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static PDDocument InsertQr(PDDocument doc, String key) throws Exception {

		PDPage pagina_qr = new PDPage();
		ByteArrayOutputStream b =  QRCode.from(key).to(ImageType.JPG).stream();
		PDImageXObject image_pdf = PDImageXObject.createFromByteArray(doc, b.toByteArray(), "qr-" + key);
		doc.addPage(pagina_qr);
		PDPageContentStream contentStream = new PDPageContentStream(doc, pagina_qr,
				PDPageContentStream.AppendMode.APPEND, true);
		PDRectangle pagina_tam = pagina_qr.getBBox();
		float size = 250.0f;
		float x = (pagina_tam.getWidth()/2 )-125;
		float y = (pagina_tam.getHeight()/2)-125;
		contentStream.drawImage(image_pdf, x, y, size, size);
		contentStream.close();

		return doc;

	}

	public static PDDocument Password(PDDocument doc, String password) throws IOException {
		AccessPermission ap = new AccessPermission();
		int keyLength = 256;
		ap.setCanModify(false);
		ap.setCanExtractContent(false);
		StandardProtectionPolicy spp = new StandardProtectionPolicy(password, password, ap);
		spp.setEncryptionKeyLength(keyLength);
		doc.protect(spp);

		return doc;

	}

	public static PDDocument Metadatos_externos(PDDocument doc, HashMap<String, String> custom_metadata)
			throws TransformerException, IOException {
		PDDocumentInformation info =  doc.getDocumentInformation();

	
		custom_metadata.forEach((key, value) -> {
			// inserta metadata
			info.setCustomMetadataValue(key, value);
			System.out.println("keys"+key+""+value);
		});
		XMPMetadata metadata = XMPMetadata.createXMPMetadata();
		// añade los valores anteriores del documento
		System.out.println(info.getKeywords());
		System.out.println(info.getProducer());

		AdobePDFSchema pdfSchema = metadata.createAndAddAdobePDFSchema();

		if(info.getKeywords()==null){
		info.setModificationDate(Calendar.getInstance());
		info.setTitle("Informe Siftag");
		info.setSubject("Informe Sistag a pedido del usuario");
		info.setAuthor("Siftag");
		info.setCreator("SIFTAG");
		info.setProducer("SIFTAG");
		info.setKeywords("SIFTAG");
		info.setCreationDate(Calendar.getInstance());
		info.setModificationDate(Calendar.getInstance());
		info.setTrapped("Unknown");
		}

		pdfSchema.setKeywords(info.getKeywords());
		pdfSchema.setProducer(info.getProducer());

		XMPBasicSchema basicSchema = metadata.createAndAddXMPBasicSchema();
		basicSchema.setModifyDate(info.getModificationDate());
		basicSchema.setCreateDate(info.getCreationDate());
		basicSchema.setCreatorTool(info.getCreator());
		basicSchema.setMetadataDate(info.getCreationDate());

		DublinCoreSchema dcSchema = metadata.createAndAddDublinCoreSchema();
		dcSchema.setTitle(info.getTitle());
		dcSchema.addCreator(info.getCreator());
		dcSchema.setDescription(info.getSubject());
		// añade los datos al documento
		PDMetadata metadataStream = new PDMetadata(doc);
		PDDocumentCatalog catalog = doc.getDocumentCatalog();
		XmpSerializer serializer = new XmpSerializer();
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		serializer.serialize(metadata, out, false);
		metadataStream.importXMPMetadata(out.toByteArray());
		catalog.setMetadata(metadataStream);
		doc.setDocumentInformation(info);
		return doc;
	}

	public static byte[] toBytes(PDDocument doc) throws IOException {

		ByteArrayOutputStream salida = new ByteArrayOutputStream();
		doc.save(salida);
		doc.close();
		return salida.toByteArray();
	}

	public static PDDocument Pdf_header_footer(PDDocument doc) throws IOException {
		int allPages = doc.getNumberOfPages();
		// PDFont font = PDType1Font.HELVETICA_BOLD;
		InputStream b = Insert_filds.class.getResourceAsStream("proyecto_logo.png");
		if (b == null) {
			throw new IOException("Error en la escritura de el archivo");
		}
		PDImageXObject img = (PDImageXObject) PDImageXObject.createFromByteArray(doc, b.readAllBytes(), "encabezado");
		PDPage p = (PDPage) doc.getPage(0);
		float media = (p.getMediaBox().getWidth() - p.getMediaBox().getHeight()) / 2;

		for (int i = 0; i < allPages; i++) {
			PDPage page = (PDPage) doc.getPage(i);
			PDRectangle pageSize = page.getMediaBox();
			PDPageContentStream contentStream = new PDPageContentStream(doc, page);
			contentStream.beginText();
			// set font and font size
			contentStream.moveTo(media, 100);
			contentStream.drawImage(img, allPages, allPages, i, i);
			// contentStream.endText();
			// contentStream.
			contentStream.close();
		}

		return doc;

	}

	public static PDDocument Crear_documento() throws IOException {
	 
		return null;


	}

}
