package main.request;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.helger.pdflayout.PDFCreationException;

import graficos.PieChar_servidor;
import io.micrometer.common.lang.NonNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import main.formatos_pdf.formato_plantilla;


@Getter
@Setter
@Data
public class Reportes_json {
  	@NotNull(message = "Datos no enviados correctamente")
	private List< List<String>> datos;
	@NotNull(message = "cabezera no enviados correctamente")
	private List<  String> cabezera;
	@NotNull(message = "titulo no enviados correctamente")
	@NotBlank(message = "titulo no enviados correctamente")
	private String titulo;
	@NotBlank(message = "titulo no enviados correctamente")
	@NotNull(message = "titulo no enviados correctamente")
	private String tipo;

	private   List<Float> size_table ;
	private  ByteArrayOutputStream informe_seleccion () throws IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException, IOException, PDFCreationException{
		switch (tipo) {
			case "basico":
				 return crear_informe_basico();
			case "pie":
				 return pie();
			default:
				return crear_informe_basico();
		}

	}

	private boolean probar_sizedatos(){

		int f =  (datos.stream().map((s)->s.size()).reduce(0,(s,n)->{
			if (n!=cabezera.size())
				return 0;
			return s+1;
		}));
		if (f!=datos.size())
			return false;
 		return true;
	}
	public ByteArrayOutputStream crear_informe_basico() throws IOException, PDFCreationException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException{
		formato_plantilla fp = new formato_plantilla();
 		PieChar_servidor g = new PieChar_servidor(500, 500, this.titulo);
		 HashMap<String,Float> img =new HashMap<String,Float>();
		img.put("Mujeres", 10f);
		img.put("Hombres", 90f);
		g.Add( img, new String[]{"RED","BLUE"}, titulo, titulo);
		fp.Imagen(new ByteArrayInputStream(g.Return_Jpg().toByteArray()), 500, 500);
		fp.Celdas(cabezera ,  datos,size_table );
 		return fp.build();
	}
	 

	public ByteArrayOutputStream pie() throws IOException, PDFCreationException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException{
		formato_plantilla fp = new formato_plantilla();
 		PieChar_servidor g = new PieChar_servidor(200, 200, this.titulo);
		 HashMap<String,Float> img =new HashMap<String,Float>();
		
		 if (datos.get(0).size()!=1  || !probar_sizedatos()  )
		 	throw new IOException("tamaño superior al indicado");
		  for (int i = 0; i < datos.get(0).size(); i++) {
				img.put(cabezera.get(i), Float.valueOf(datos.get(0).get(i)));
			}
		g.Add( img, new String[]{"RED","BLUE"}, titulo, titulo);
		fp.Imagen(new ByteArrayInputStream(g.Return_Jpg().toByteArray()), 200, 500);
		fp.Celdas(cabezera ,  datos,  size_table
		);
		//datos.values().stream().map(s->Float.toString(s)).collect(Collectors.toList()) );
		return fp.build();
	}
	 
	public ByteArrayOutputStream tabla() throws IOException, PDFCreationException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException, SecurityException{
		formato_plantilla fp = new formato_plantilla();
 		 if ( !probar_sizedatos()  )
		 	throw new IOException("tamaño superior al indicado");  
		fp.Celdas(cabezera ,datos,size_table);
 		return fp.build();
	}
	 
}
