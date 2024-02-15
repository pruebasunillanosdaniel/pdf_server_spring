package graficos;

import java.awt.Color;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

import org.knowm.xchart.DialChart;
import org.knowm.xchart.PieChart;
import org.knowm.xchart.style.colors.SeriesColors;

public class DialChart_prueba extends Graficos_servidor {

	
	public DialChart_prueba(int w , int h ) {
		
		p =  new DialChart(w,h);
		
	}

 
	public void Add(HashMap<String, Float> data, String[] colores, String xlabel, String ylabel)
			throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException {
		// TODO Auto-generated method stub
		  for ( Entry<String, Float>  u : data.entrySet()) {
		 	( (DialChart) p).addSeries(u.getKey(), u.getValue(),"  "); 
	 	}
		 
		 
		 Color[] colores_pedidos = new Color[colores.length];
		 for (int i = 0; i < colores.length; i++)colores_pedidos[i]=(Color)Color.class
				 .getField(colores[i].toUpperCase())
				 .get(null);
		 
		// p.setXAxisTitle(xlabel);
		// p.setYAxisTitle(ylabel);
		// p.getStyler().setSeriesColors(colores_pedidos);
	}
	
	
}
