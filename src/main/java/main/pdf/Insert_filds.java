package main.pdf;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.cos.COSArray;
import org.apache.pdfbox.cos.COSBase;
import org.apache.pdfbox.cos.COSDictionary;
import org.apache.pdfbox.cos.COSInteger;
import org.apache.pdfbox.cos.COSName;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentCatalog;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDPageLabels;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;
import org.apache.pdfbox.pdmodel.interactive.form.PDAcroForm;
import org.apache.pdfbox.pdmodel.interactive.form.PDCheckBox;
import org.apache.pdfbox.pdmodel.interactive.form.PDField;
import org.apache.pdfbox.pdmodel.interactive.form.PDTextField;
import org.apache.pdfbox.pdmodel.interactive.measurement.PDNumberFormatDictionary;

public class Insert_filds {

	public <T> byte[] Insertar(String Nombre, String Templete, HashMap<String, T> Mapa) {

		File Archivo = new File(Templete);
		if (!Archivo.canRead()) {
			System.err.println("error archivo con temmplete" + Templete +" no se puede leer");
			return new byte[] {};
		}
		try (PDDocument doc1 = Loader.loadPDF(Archivo)) {
 
			PDAcroForm acroForm = doc1.getDocumentCatalog().getAcroForm();
 			if (acroForm==null) {System.out.println("no hay forms  ") ; return new byte[] {};};
			Mapa.forEach((key, value) -> {
				try {
					
					System.out.println(key);
					PDField par = acroForm.getField(key);
					if (par == null) return;

					if (value instanceof byte[]) {
						Save_image(key, par, doc1, (byte[]) value);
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
			ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			doc1.save(byteArrayOutputStream);
			//doc1.save("/home/servidor/Escritorio/pruebapdf/nuevo.pdf");
			doc1.close();
			return byteArrayOutputStream.toByteArray();
			
			

		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.err.println(e.getMessage());
			e.printStackTrace();
		}

		return null;

	}

	public void Save_image(String nombre, PDField casilla, PDDocument doc, byte[] image)   {
		COSDictionary diccionario_casilla = casilla.getCOSObject();
		COSArray Datos_rectangulo = (COSArray) diccionario_casilla.getDictionaryObject(COSName.RECT);
 		PDRectangle rectangulo = new   PDRectangle(Datos_rectangulo);
 		 
 		
		float size = rectangulo.getHeight();
		float x = rectangulo.getLowerLeftX();
		float y = rectangulo.getLowerLeftY();
		  
		COSDictionary page_n = doc.getPage(0).getCOSObject();
		COSArray page_n_array = (COSArray) diccionario_casilla.getDictionaryObject(COSName.RECT);
 		PDRectangle page_rect = new   PDRectangle(Datos_rectangulo);
 
 		float yy = rectangulo.getLowerLeftY();	
 		int num_doc = doc.getNumberOfPages();
 		
 		System.out.println("tamaño y original " + y );
 		int page = (int)  Math.ceil((yy*num_doc)/y)-1;
 		
 
		
 		 try {
			PDImageXObject image_pdf = PDImageXObject.createFromByteArray(doc, image, nombre);
			PDPageContentStream contentStream = new PDPageContentStream(doc, doc.getPage( page),
					PDPageContentStream.AppendMode.APPEND, true);

			contentStream.drawImage(image_pdf, x, y, size, size);
			contentStream.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 

	}

}
