package graficos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.knowm.xchart.BitmapEncoder;
import org.knowm.xchart.BitmapEncoder.BitmapFormat;
import org.knowm.xchart.VectorGraphicsEncoder;
import org.knowm.xchart.VectorGraphicsEncoder.VectorGraphicsFormat;
import org.knowm.xchart.internal.chartpart.Chart;




public abstract class   Graficos_servidor {
	public Chart p;
	
  
	//public abstract void  Add( HashMap<String,Float> data, String[] colores , String xlabel ,String ylabel ) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException  ;
		 
 
		
 
	
	public   ByteArrayOutputStream  Return_Jpg() throws IOException {
		// TODO Auto-generated method stub
 		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();

		//BitmapEncoder.saveBitmapWithDPI(null, null, null, 0);
		BitmapEncoder.saveBitmap(p, byteArrayOutputStream, BitmapFormat.PNG);
		//VectorGraphicsEncoder.saveVectorGraphic(p, byteArrayOutputStream, VectorGraphicsFormat.SVG);
		byteArrayOutputStream.flush();
		return  byteArrayOutputStream;
	}

	

	
}
