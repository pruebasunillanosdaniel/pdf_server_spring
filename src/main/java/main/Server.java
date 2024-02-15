package main;

 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import main.pdf.Json_pdf;

import java.util.ArrayList;

import org.springframework.boot.context.properties.bind.BindResult;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;

@RestController
@RequestMapping("/pdf")
  public class Server {
	@GetMapping
    public String probar_ip(  ) {return "<h1>ok  - - -   OK</h1>";}
  
    @PostMapping 
     public ResponseEntity< ?>   Crear_pdf(@Valid @RequestBody Json_pdf user,BindingResult ERROR_ESTRUCTURA) {
    	System.out.println(user);
    	if (ERROR_ESTRUCTURA.hasErrors()) {
    		ArrayList s = new ArrayList<String>();
    		ERROR_ESTRUCTURA.getFieldErrors().forEach( v-> {s.add(v.getDefaultMessage())  ; });
    		return new ResponseEntity<> ( s,HttpStatus.BAD_REQUEST  );
    	}
    	System.out.println(user);
    	return new ResponseEntity<>( user.Crear_pdf(),HttpStatus.OK  );
    }
}


 