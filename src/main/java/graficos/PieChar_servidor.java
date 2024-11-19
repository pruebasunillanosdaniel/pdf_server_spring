package graficos;

import java.awt.Color;
 
import java.util.HashMap;
 import java.util.Map.Entry;

 
import org.knowm.xchart.PieChart;

public class PieChar_servidor extends Graficos_servidor {

	public PieChar_servidor(int w , int h ,String title) {
	
		p =  new PieChart(w,h);
		p.setTitle(title);
 
	}
	
 
	public void Add(HashMap<String, Float> data, String[] colores, String xlabel, String ylabel)
			throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException {
 		 for ( Entry<String, Float>  u : data.entrySet()) {
			( (PieChart) p).addSeries(u.getKey(), u.getValue()); 
		}
		Color[] colores_pedidos ; 
		if(colores !=null &&colores.length>0){ 
		 colores_pedidos = new Color[colores.length];
		 for (int i = 0; i < colores.length; i++)colores_pedidos[i]=(Color)Color.class
				 .getField(colores[i].toUpperCase())
				 .get(null);
		}else{
			colores_pedidos = new Color[data.size()];
			int div = Math.floorDiv(253, data.size());
			for (int i = 0; i < data.size(); i++)
			colores_pedidos[i]= new Color(div*i);
		}
		 p.setXAxisTitle(xlabel);
		 p.setYAxisTitle(ylabel);
		 p.getStyler().setSeriesColors(colores_pedidos);
	}
	
}
