package main;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import graficos.XY_CHART_servidor;
import main.pdf.Insert_filds;
import main.request.Reportes_json;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;
import org.springframework.web.bind.annotation.RestController;

import com.helger.pdflayout.PDFCreationException;
@EnableAutoConfiguration(exclude={DataSourceAutoConfiguration.class,HibernateJpaAutoConfiguration.class})
@SpringBootApplication
@RestController
  public class Main {

	public static void main(String[] args) throws IOException, PDFCreationException {
	 	SpringApplication.run(Main.class, args);
	}
	 
	
	//@SuppressWarnings("unchecked")
	public <V> void  probar() throws Exception{ 
		//FileInputStream imagen = new FileInputStream("/home/servidor/Escritorio/pruebapdf/img.jpeg");
		/* 
		HashMap<String,V> mapa  = new HashMap<String,V>();
		Insert_filds var = new Insert_filds();
		
		XY_CHART_servidor pp = new XY_CHART_servidor(660, 600,"ll");
		HashMap<String,double[]> datos  = new HashMap<String,double[]>() ;
		datos.put("malo",  new double[] {1.0,5.6});
		datos.put("bueno",  new double[] {1.0,-1.6});

		//datos.put("bueno", 0.8f);

		pp.Add(datos,new double[] {1,2}, new String[] {"yellow","red"}, "si", "no");
		 byte[] b = pp.Return_image();
		System.out.println(b.length);
		
		if (b.length==0) {
			System.err.println("Error imagen de tamaño m "+ b.length);
			return;
		}
		
		mapa.put("imagen", (V) b );
		mapa.put("texto", (V)"este es un texto ignorenme solo quiero dormir");
 
		//var.Insertar("nuevo.pdf", "/home/servidor/Escritorio/pruebapdf/pdf.pdf", mapa);
		*/
 
	}

}
