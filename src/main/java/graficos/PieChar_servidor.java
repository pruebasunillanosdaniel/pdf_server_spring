package graficos;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

import org.knowm.xchart.BitmapEncoder;
import org.knowm.xchart.DialChart;
import org.knowm.xchart.BitmapEncoder.BitmapFormat;
import org.knowm.xchart.PieChart;

public class PieChar_servidor extends Graficos_servidor {

	public PieChar_servidor(int w , int h ,String title) {
	
		p =  new PieChart(w,h);
	 
 
	}
	
 
	public void Add(HashMap<String, Float> data, String[] colores, String xlabel, String ylabel)
			throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException {
		// TODO Auto-generated method stub
		 for ( Entry<String, Float>  u : data.entrySet()) {
			( (PieChart) p).addSeries(u.getKey(), u.getValue()); 
		}
		 
		 Color[] colores_pedidos = new Color[colores.length];
		 for (int i = 0; i < colores.length; i++)colores_pedidos[i]=(Color)Color.class
				 .getField(colores[i].toUpperCase())
				 .get(null);
		 p.setXAxisTitle(xlabel);
		 p.setYAxisTitle(ylabel);
		 p.getStyler().setSeriesColors(colores_pedidos);
	}
	
}
