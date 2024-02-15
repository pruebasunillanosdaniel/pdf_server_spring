package graficos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map.Entry;

import org.knowm.xchart.BitmapEncoder;
import org.knowm.xchart.DialChart;
 import org.knowm.xchart.BitmapEncoder.BitmapFormat;
import org.knowm.xchart.internal.chartpart.Chart;

public abstract class   Graficos_servidor {
	public Chart p;
	
  
	//public abstract void  Add( HashMap<String,Float> data, String[] colores , String xlabel ,String ylabel ) throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException  ;
		 
 
		
 
	
	public   byte[] Return_image() throws IOException {
		// TODO Auto-generated method stub
 
		ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
		BitmapEncoder.saveBitmap(p, byteArrayOutputStream, BitmapFormat.JPG);
		return byteArrayOutputStream.toByteArray() ;
	}

	

	
}
