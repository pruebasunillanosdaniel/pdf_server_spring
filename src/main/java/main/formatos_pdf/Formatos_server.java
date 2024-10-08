package main.formatos_pdf;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;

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

import com.helger.pdflayout.PDFCreationException;

import main.pdf.Insert_filds;
import main.request.Reportes_json;

@RestController
@RequestMapping("/formatos")
public class Formatos_server {
    @PostMapping

    public ResponseEntity<?> CrearFormatos( @RequestBody Reportes_json user,BindingResult ERROR_ESTRUCTURA){
if (ERROR_ESTRUCTURA.hasErrors()) {
    		ArrayList<String> s = new ArrayList<String>();
    		ERROR_ESTRUCTURA.getFieldErrors().forEach( v-> {
				s.add(v.getDefaultMessage())  ;
				System.err.println("Error->"+v.getDefaultMessage());
			 });
    		return new ResponseEntity<> ( s,HttpStatus.BAD_REQUEST  );
    	}

        Reportes_json r = user;
        byte[] datos;
        try {
            informe_metodos m = new informe_metodos(r);
            datos = m.informe_seleccion().toByteArray();
            PDDocument d= Insert_filds.Password(Loader.loadPDF(datos),r.getPassword());
            datos=Insert_filds.toBytes(d);
            return ResponseEntity.ok()
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .contentLength( datos.length)
            .header(HttpHeaders.CONTENT_DISPOSITION,
                    ContentDisposition.attachment()
                        .filename("Informe.pdf")
                        .build().toString())
            .body(datos);

        } catch (IOException | PDFCreationException | IllegalArgumentException | IllegalAccessException | NoSuchFieldException | SecurityException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return ResponseEntity.internalServerError().body("error en el servicio,pdf no pudo ser generado");
        }
        
    }
}
