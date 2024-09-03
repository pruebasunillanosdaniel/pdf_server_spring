package main;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import main.pdf.Insert_filds;
import main.pdf.Json_pdf;
import minio_client.Cliente_minio;
import utils.utilidades;

import java.util.Calendar;  

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;

@RestController
@RequestMapping("/pdf")
public class Server {

	@PatchMapping
	public String probar_ip() {
		return "<h1>ok  - - -   No ok</h1>";
	}

	@GetMapping("/{bucket_info}/{user_id}")

	public  ResponseEntity< ?> Get_pdf(@PathVariable   String bucket_info , @PathVariable String user_id ){
		ArrayList<String> s = new ArrayList<String>();
		HashMap<String,String> metadatos = new HashMap<String,String>();

		Cliente_minio minio = new Cliente_minio();
		try {
			byte [] datos=minio.Get_data(bucket_info);
			PDDocument doc =Insert_filds.Get_documeto_bytes(datos);
			metadatos.put("Simag_user_get", user_id);
			metadatos.put("Simag_time_export",  utilidades.getTimeIso());

			Insert_filds.Metadatos_externos(doc,metadatos);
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

	@PostMapping 
     public ResponseEntity< ?>   Crear_pdf(  @RequestBody Json_pdf user,BindingResult ERROR_ESTRUCTURA) {
    	System.out.println("Empieza pdf render");
    	if (ERROR_ESTRUCTURA.hasErrors()) {
    		ArrayList<String> s = new ArrayList<String>();
    		ERROR_ESTRUCTURA.getFieldErrors().forEach( v-> {
				s.add(v.getDefaultMessage())  ;
				System.err.println("Error->"+v.getDefaultMessage());
			 });
    		return new ResponseEntity<> ( s,HttpStatus.BAD_REQUEST  );
    	}
    	try   {
			 boolean datos =user.Crear_pdf();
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
}
