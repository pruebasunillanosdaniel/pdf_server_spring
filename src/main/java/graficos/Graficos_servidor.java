package graficos;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.knowm.xchart.BitmapEncoder;
import org.knowm.xchart.BitmapEncoder.BitmapFormat;
import org.knowm.xchart.internal.chartpart.Chart;

public abstract class   Graficos_servidor {
	public Chart p;
	
  
	//public abstract void  Add( HashMap<String,Float> data, String[] colores , String xlabel ,String ylabel ) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException  ;
		 
 
		
 
	
	public   ByteArrayOutputStream  Return_Jpg() throws IOException {
		// TODO Auto-generated method stub
 
		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		BitmapEncoder.saveBitmap(p, byteArrayOutputStream, BitmapFormat.JPG);
		byteArrayOutputStream.flush();
		return  byteArrayOutputStream;
	}

	

	
}
