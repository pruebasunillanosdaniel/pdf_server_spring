package graficos;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.knowm.xchart.PieChart;
import org.knowm.xchart.PieChartBuilder;
import org.knowm.xchart.PieSeries;
import org.knowm.xchart.internal.chartpart.Chart;
import org.knowm.xchart.internal.chartpart.Legend_;
import org.knowm.xchart.internal.chartpart.Legend_Pie;
import org.knowm.xchart.internal.chartpart.Plot_Pie;
import org.knowm.xchart.internal.series.Series;
import org.knowm.xchart.style.PieStyler;
import org.knowm.xchart.style.Styler;
import org.knowm.xchart.style.Styler.LegendPosition;

 
public class PieChar_servidor extends Graficos_servidor {

	public PieChar_servidor(int w , int h ,String title) {
	    Font fontFace = new Font(Font.MONOSPACED  ,Font.PLAIN, 6 );
		p =  new PieChartBuilder().width(w).height(h).title(title).build();;
		 Chart l =p;
		 
		p.getStyler().setLegendPosition(LegendPosition.InsideNE);
		p.getStyler().setLegendFont(fontFace );
		p.getStyler().setLegendSeriesLineLength(1) ;

		p.getStyler().setLegendPadding(1 );
		p.getStyler().setPlotBorderVisible(true);
		p.getStyler().setChartPadding(10);
		//p.getStyler().setChartPadding(5);

		//p.getStyler().setLegendPadding(10);
	}
	
 
	public void Add(Map<String, Float> data, String[] colores, String xlabel, String ylabel)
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
		 /// p.getStyler().setPlotContentSize(1);
	}
	
	 

}


 

class PieChar_modificar extends PieChart{

	 /**
   * Constructor - the default Chart Theme will be used (XChartTheme)
   *
   * @param width
   * @param height
   */
  public PieChar_modificar(int width, int height) {
	 
    super(width, height );
    plot = new Plot_Pie<PieStyler, PieSeries>(this);
    legend = new Legend_Pie<PieStyler, PieSeries>(this);
    }


}


 
  
  