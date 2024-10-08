
package main.utils_web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ping")
public class utils {
    @GetMapping 

	public  ResponseEntity< ?> ping( ){
       return new ResponseEntity<> ("ok",HttpStatus.OK  );
    }
	
}
