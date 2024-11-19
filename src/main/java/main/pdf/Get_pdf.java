package main.pdf;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
 import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import main.types.Get_pdf_type;
 import minio_client.Cliente_minio;
import utils.utilidades;

@RestController
@RequestMapping("/pdf_get")
public class Get_pdf {
    @PostMapping 
	public  ResponseEntity< ?> POst_pdf( @RequestBody   Get_pdf_type bucket_info , 
     BindingResult ERROR_ESTRUCTURA){
		if (ERROR_ESTRUCTURA.hasErrors()) {
    		ArrayList<String> s = new ArrayList<String>();
    		ERROR_ESTRUCTURA.getFieldErrors().forEach( v-> {
				s.add(v.getDefaultMessage())  ;
				System.err.println("Error->"+v.getDefaultMessage());
			 });
    		return new ResponseEntity<> ( s,HttpStatus.BAD_REQUEST  );
    	}
    
		 
		ArrayList<String> s = new ArrayList<String>();
		HashMap<String,String> metadatos = new HashMap<String,String>();

		Cliente_minio minio = new Cliente_minio();
		try {
			String bucket_key = java.net.URLDecoder.decode(bucket_info.getBucketkey(), StandardCharsets.UTF_8);

			byte [] datos=minio.Get_data_bucket( bucket_key,bucket_info.getBucket());
			PDDocument doc =Insert_filds.Get_documeto_bytes(datos);
			String userid = java.net.URLDecoder.decode(bucket_info.getUserid(), StandardCharsets.UTF_8);

			metadatos.put("Simag_user_get",  userid);
			metadatos.put("Simag_time_export",  utilidades.getTimeIso());
			doc=Insert_filds.Metadatos_externos(doc,metadatos);
			doc=Insert_filds.InsertQr(doc, userid );
			//HttpHeaders responseHeaders = new HttpHeaders();
			//responseHeaders.set("Content-Type", MediaType.APPLICATION_OCTET_STREAM_VALUE );
    		//return new ResponseEntity<> (  Insert_filds.toBytes(doc),responseHeaders,HttpStatus.OK  );
			return  new ResponseEntity<> (Insert_filds.toBytes(doc),HttpStatus.OK);

		} catch (Exception e) {
 			e.printStackTrace();
			s.add(e.getMessage());
			return new ResponseEntity<> ( s,HttpStatus.INTERNAL_SERVER_ERROR  );
		}
		
		 
	}
}
