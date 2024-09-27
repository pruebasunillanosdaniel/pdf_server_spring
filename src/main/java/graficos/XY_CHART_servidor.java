package graficos;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map.Entry;

import org.knowm.xchart.PieChart;
import org.knowm.xchart.XYChart;

public class XY_CHART_servidor  extends Graficos_servidor{
	public XY_CHART_servidor(int w , int h ,String title) {	
		p =  new XYChart(w,h);
	}
	
 
	public void Add(HashMap<String, double[]> data, double[] xdata , String[] colores, String xlabel, String ylabel)
			throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException {
  
		for ( Entry<String, double[]>  u : data.entrySet()) {
			( (XYChart) p).addSeries(u.getKey(), xdata, u.getValue() );
		}
		 
		 Color[] colores_pedidos = new Color[colores.length];
		 for (int i = 0; i < colores.length; i++)
		 colores_pedidos[i]=(Color)Color.class
				 .getField(colores[i].toUpperCase())
				 .get(null);
		 p.setXAxisTitle(xlabel);
		 p.setYAxisTitle(ylabel);
		 p.getStyler().setSeriesColors(colores_pedidos);
 	}
	
}
