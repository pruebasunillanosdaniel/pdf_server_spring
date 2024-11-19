package main.pdf;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
 import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import main.types.Json_pdf;
import minio_client.Cliente_minio;
import utils.utilidades;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import java.net.URLDecoder;
@RestController
@RequestMapping("/pdf")
public class Server {

	@PatchMapping
	public String probar_ip() {
		return "<h1>ok  - - -   No ok</h1>";
	}

	@GetMapping("/{user_id}/{bucket_info}")
	public  ResponseEntity< ?> Get_pdf(  @PathVariable String user_id  ,@PathVariable   String bucket_info  ) {
		 
		ArrayList<String> s = new ArrayList<String>();
		HashMap<String,String> metadatos = new HashMap<String,String>();

		Cliente_minio minio = new Cliente_minio();
		try {
			System.out.print(bucket_info);
			System.out.println(":::bucketinfo");

			bucket_info =  URLDecoder.decode(bucket_info, StandardCharsets.UTF_8);
			System.out.print(bucket_info);
			System.out.println(":::bucketinfodecode");
			byte [] datos=minio.Get_data(bucket_info);
			PDDocument doc =Insert_filds.Get_documeto_bytes(datos);
			user_id = java.net.URLDecoder.decode(user_id, StandardCharsets.UTF_8);

			metadatos.put("Simag_user_get", user_id);
			metadatos.put("Simag_time_export",  utilidades.getTimeIso());
			doc=Insert_filds.Metadatos_externos(doc,metadatos);
			doc=Insert_filds.InsertQr(doc, user_id );
			HttpHeaders responseHeaders = new HttpHeaders();
			responseHeaders.set("Content-Type", " application/pdf");
    		return new ResponseEntity<> (  Insert_filds.toBytes(doc),responseHeaders,HttpStatus.OK  );

		} catch (Exception e) {
 			e.printStackTrace();
			s.add(e.getMessage());
			return new ResponseEntity<> ( s,HttpStatus.INTERNAL_SERVER_ERROR  );
		}
		
		 
	}

	public boolean Crear_pdf(Json_pdf user ) throws Throwable {
		Insert_filds id = new Insert_filds();
		HashMap<String, String> m = new HashMap<String, String>(user.getParametros());
		return id.Insertar_filds(user.getNombre_nuevo(), user.getTemplete(), user.getBucket(), m, user.getUsuario() ) ;
 	}

	 /* 
	@PostMapping 
	//Creacion de archiovos con formularios 
     public ResponseEntity< ?>   Creacion_pdf_filds(  @RequestBody Json_pdf<?> user,
	 BindingResult ERROR_ESTRUCTURA) {
     	if (ERROR_ESTRUCTURA.hasErrors()) {
    		ArrayList<String> s = new ArrayList<String>();
    		ERROR_ESTRUCTURA.getFieldErrors().forEach( v-> {
				s.add(v.getDefaultMessage())  ;
				System.err.println("Error->"+v.getDefaultMessage());
			 });
    		return new ResponseEntity<> ( s,HttpStatus.BAD_REQUEST  );
    	}
    	try   {
			 boolean datos = Crear_pdf(user);
			HttpHeaders responseHeaders = new HttpHeaders();
			//responseHeaders.set("Content-Type", " application/pdf");
			ResponseEntity<Boolean> entidad=new ResponseEntity<Boolean>( datos,responseHeaders,HttpStatus.OK  );
 			return entidad;
		} catch (Throwable e) {
			e.printStackTrace();
			ResponseEntity<String> entidad=new ResponseEntity<String>(  e.getMessage(),HttpStatus.BAD_REQUEST  );
			return entidad;
		}  
	  
	}
		 
		*/
	@PostMapping
	public ResponseEntity <?> Creacion_filds_data (@RequestBody Json_pdf<?> user,
	BindingResult ERROR_ESTRUCTURA){
		if (ERROR_ESTRUCTURA.hasErrors()) {
    		ArrayList<String> s = new ArrayList<String>();
    		ERROR_ESTRUCTURA.getFieldErrors().forEach( v-> {
				s.add(v.getDefaultMessage())  ;
				System.err.println("Error->"+v.getDefaultMessage());
			 });
    		return new ResponseEntity<> ( s,HttpStatus.BAD_REQUEST  );
    	}
		try   {
			Insert_filds id = new Insert_filds();
			HashMap<String, String> m = new HashMap<String, String>(user.getParametros());
			 byte[] datos = id.Insertar_filds_data(user.getNombre_nuevo(), user.getTemplete(), user.getBucket(), m, user.getUsuario());
			PDDocument d= Insert_filds.InsertQr(Loader.loadPDF(datos),"");
			d= Insert_filds.Metadatos_externos(d,m);
			
		return  new ResponseEntity<> (Insert_filds.toBytes(d),HttpStatus.OK);
		 
	   } catch (Throwable e) {
		   e.printStackTrace();
		   ResponseEntity<String> entidad=new ResponseEntity<String>(  e.getMessage(),HttpStatus.BAD_REQUEST  );
		   return entidad;
	   }  

	}
}