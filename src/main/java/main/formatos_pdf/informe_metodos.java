package main.formatos_pdf;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

import com.helger.pdflayout.PDFCreationException;

import graficos.DialChart_prueba;
import graficos.PieChar_servidor;
import main.types.Reportes_json;

public class informe_metodos {

    private Reportes_json r;
    public informe_metodos(Reportes_json r){
        this.r=r;
    }   


	private   List<Float> size_table ;
	 public  ByteArrayOutputStream informe_seleccion () throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException, IOException, PDFCreationException{
		switch (r.getTipo()) {
			case "basico":
				 return crear_informe_basico();
			case "pie":
				 return pie();
			case "tabla":
				 return tabla();
			case "dial":
				 return DialChart();
			default:
				return crear_informe_basico();
		}

	}
	 
	private boolean probar_sizedatos(){
		System.err.println(r.getDatos());

		int f =  (r.getDatos().stream().map((s)->s.size()).reduce(0,(s,n)->{
			if (n!=r.getCabezera().size())
				return 0;
			return s+1;
		}));
		if (f!=r.getDatos().size())
			return false;
 		return true;
	}
	public ByteArrayOutputStream crear_informe_basico() throws IOException, PDFCreationException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException{
		formato_plantilla fp = new formato_plantilla();
 		PieChar_servidor g = new PieChar_servidor(500, 500, r.getTitulo());
		 HashMap<String,Float> img =new HashMap<String,Float>();
		img.put("Mujeres", 10f);
		img.put("Hombres", 90f);
		g.Add( img, new String[]{"RED","BLUE"}, r.getTitulo(), r.getTitulo());
		fp.Imagen(new ByteArrayInputStream(g.Return_Jpg() ) );
		fp.Celdas(r.getCabezera() ,  r.getDatos(),size_table );
 		return fp.build();
	}
	 

	public ByteArrayOutputStream pie() throws IOException, PDFCreationException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException{
		formato_plantilla fp = new formato_plantilla();
 		PieChar_servidor g = new PieChar_servidor(500, 500, r.getTitulo());
		 LinkedHashMap<String,Float> img =new LinkedHashMap<String,Float>();
		 System.out.println(r.getDatos().size());
		 if (  !probar_sizedatos()  )
		 	throw new IOException("tamaño superior al indicado");
		for (int i = 0; i < r.getDatos().size(); i++) {
			img.put(r.getDatos().get(i).get(0), Float.valueOf(r.getDatos().get(i).get(1)));
		}
		String[] c= new String[]{};
		if(r.getColores()!=null){
			c=r.getColores().toArray(new String[0]);
		}
		fp.Add_parrafo(r.getTitulo(),14);

 		g.Add( img, c  , r.getTitulo(), r.getTitulo());
		fp.Imagen(new ByteArrayInputStream(g.Return_Jpg() ) );
		fp.Celdas(r.getCabezera() ,  r.getDatos(),  r.getSizes() );
  
		return fp.build();
	}
	 
	public ByteArrayOutputStream tabla() throws IOException, PDFCreationException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException{
		formato_plantilla fp = new formato_plantilla();
 		 if ( !probar_sizedatos()  )
		throw new IOException("tamaño superior al indicado");
		fp.Add_parrafo(r.getTitulo(),14);
		fp.Celdas(r.getCabezera() ,r.getDatos(),this.r.getSizes());
 		return fp.build();
	}


	public ByteArrayOutputStream DialChart() throws IOException, PDFCreationException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException{
		formato_plantilla fp = new formato_plantilla();
 		DialChart_prueba  g = new DialChart_prueba(500, 500);

		 LinkedHashMap<String,Float> img =new LinkedHashMap<String,Float>();
 		 
		for (int i = 0; i < r.getDatos().size(); i++) {
			img.put(r.getDatos().get(i).get(0), Float.valueOf(r.getDatos().get(i).get(1)));
		}
		String[] c= new String[]{};
		if(r.getColores()!=null){
			c=r.getColores().toArray(new String[0]);
		}
		fp.Add_parrafo(r.getTitulo(),14);

 		g.Add( img, c  , r.getTitulo(), r.getTitulo());
		fp.Imagen(new ByteArrayInputStream(g.Return_Jpg() ) );
		fp.Celdas(r.getCabezera() ,  r.getDatos(),  r.getSizes() );
		return   fp.build();
	}

}
