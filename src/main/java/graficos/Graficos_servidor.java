package graficos;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;

import javax.imageio.IIOImage;
import javax.imageio.ImageIO;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOInvalidTreeException;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.ImageOutputStream;

import org.knowm.xchart.BitmapEncoder;
import org.knowm.xchart.BitmapEncoder.BitmapFormat;
import org.knowm.xchart.VectorGraphicsEncoder;
import org.knowm.xchart.VectorGraphicsEncoder.VectorGraphicsFormat;
import org.knowm.xchart.internal.chartpart.Chart;

public abstract class Graficos_servidor {
	public Chart p;

	// public abstract void Add( HashMap<String,Float> data, String[] colores ,
	// String xlabel ,String ylabel ) throws IllegalArgumentException,
	// IllegalAccessException, NoSuchFieldException, SecurityException ;

	public byte[] Return_Jpg() throws IOException {
		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		return Dpiimage(byteArrayOutputStream).toByteArray();
		// BitmapEncoder.saveBitmapWithDPI(p, "grafica.png", BitmapFormat.PNG, 300);
		// BitmapEncoder.saveBitmap(p, byteArrayOutputStream, BitmapFormat.PNG);
		// VectorGraphicsEncoder.saveVectorGraphic(p, byteArrayOutputStream,
		// VectorGraphicsFormat.SVG);

		// byteArrayOutputStream.flush();
		// byte [] b=byteArrayOutputStream.toByteArray();
		// byteArrayOutputStream.close();
		// return b;
	}

	public ByteArrayOutputStream Dpiimage(ByteArrayOutputStream byteArrayOutputStream) {
		double scaleFactor = 1;
		BufferedImage bufferedImage = new BufferedImage(
				(int) (p.getWidth() * scaleFactor),
				(int) (p.getHeight() * scaleFactor),
				BufferedImage.TYPE_INT_RGB);

		Graphics2D graphics2D = bufferedImage.createGraphics();

		// AffineTransform at = graphics2D.getTransform();
		// at.scale(scaleFactor, scaleFactor);
		// graphics2D.setTransform(at);

		p.paint(graphics2D, p.getWidth(), p.getHeight());
		Iterator<ImageWriter> writers = ImageIO.getImageWritersByFormatName(BitmapFormat.PNG.toString());
		if (writers.hasNext()) {
			ImageWriter writer = writers.next();
			// instantiate an ImageWriteParam object with default compression options
			ImageWriteParam iwp = writer.getDefaultWriteParam();

			ImageTypeSpecifier typeSpecifier = ImageTypeSpecifier
					.createFromBufferedImageType(BufferedImage.TYPE_INT_RGB);
			IIOMetadata metadata = writer.getDefaultImageMetadata(typeSpecifier, iwp);
	//		if (metadata.isReadOnly() || !metadata.isStandardMetadataFormatSupported()) {
	//			throw new IllegalArgumentException(
	//					"It is not possible to set the DPI on a bitmap with "
	//							+ "PNG"
	//							+ " format!! Try another format.");
	//		}

			try {
				setDPI(metadata, 300);
				ImageOutputStream ios = ImageIO.createImageOutputStream(byteArrayOutputStream);
				writer.setOutput(ios);
				IIOImage image = new IIOImage(bufferedImage, null, metadata);
				writer.write(null, image, iwp);
				writer.dispose();

				return byteArrayOutputStream;
 
			} catch (IOException e) {
 				e.printStackTrace();
				return new ByteArrayOutputStream();
			}

		}
		return byteArrayOutputStream;
	}

	private static void setDPI(IIOMetadata metadata, int DPI) throws IIOInvalidTreeException {
		// for PNG, it's dots per millimeter
		double dotsPerMilli = 1.0 * DPI / 10 / 2.54;

		IIOMetadataNode horiz = new IIOMetadataNode("HorizontalPixelSize");
		horiz.setAttribute("value", Double.toString(dotsPerMilli));

		IIOMetadataNode vert = new IIOMetadataNode("VerticalPixelSize");
		vert.setAttribute("value", Double.toString(dotsPerMilli));

		IIOMetadataNode dim = new IIOMetadataNode("Dimension");
		dim.appendChild(horiz);
		dim.appendChild(vert);

		IIOMetadataNode root = new IIOMetadataNode("javax_imageio_1.0");
		root.appendChild(dim);

		metadata.mergeTree("javax_imageio_1.0", root);
	}
}
