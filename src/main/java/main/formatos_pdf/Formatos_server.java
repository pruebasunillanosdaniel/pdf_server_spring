package main.formatos_pdf;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import javax.xml.transform.TransformerException;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.xmlgraphics.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
 import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.helger.pdflayout.PDFCreationException;

import main.pdf.Insert_filds;
import main.types.Reportes_json;
import utils.utilidades;

@RestController
@RequestMapping("/formatos")
public class Formatos_server {
    @PostMapping

    public ResponseEntity<?> CrearFormatos( @RequestBody Reportes_json user,BindingResult ERROR_ESTRUCTURA) throws JsonProcessingException{ 
if (ERROR_ESTRUCTURA.hasErrors()) {
    		ArrayList<String> s = new ArrayList<String>();
            ObjectMapper mm = new ObjectMapper();
            String ss =mm.writeValueAsString(user);
            System.out.println(ss);
     		ERROR_ESTRUCTURA.getFieldErrors().forEach( v-> {
				s.add(v.getDefaultMessage())  ;
                s.add(v.getField())  ;
                System.err.println(v.getField());
				System.err.println("Error->"+v.getDefaultMessage());
			 });
    		return new ResponseEntity<> ( s,HttpStatus.BAD_REQUEST  );
    	}

        Reportes_json r = user;
        byte[] datos;
        try {
            HashMap<String,String> metadatos = new HashMap<String,String>();

            metadatos.put("Simag_user_get", r.getUser());
			metadatos.put("Simag_time_export",  utilidades.getTimeIso());
            informe_metodos m = new informe_metodos(r);
        
             datos = m.informe_seleccion().toByteArray();
            PDDocument d= Insert_filds.Password(Loader.loadPDF(datos),r.getPassword());
            d= Insert_filds.Metadatos_externos(d, metadatos);
            d= Insert_filds.InsertQr(d, r.getUser());
            datos=Insert_filds.toBytes(d);
            System.out.println("Formatos documento");
            return ResponseEntity.ok()
            .contentType(MediaType.APPLICATION_PDF)
            .contentLength( datos.length)
            .header(HttpHeaders.CONTENT_DISPOSITION,
                    ContentDisposition.attachment()
                        .filename("Informe.pdf")
                        .build().toString())
            .body(datos);

        } catch (  Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            HashMap m = new HashMap<>();
            m.put("Error", e.getMessage());
            return ResponseEntity.internalServerError().body(e);
        }
        
    }
}
