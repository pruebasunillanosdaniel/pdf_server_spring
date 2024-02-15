package main.pdf;

 import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import io.micrometer.common.lang.NonNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import lombok.Singular;
@Getter
@Setter
@Data
public  class Json_pdf  <T> {
	@NonNull
	@NotBlank
	 private String templete ;
	@NonNull
	@NotBlank
	 private String nombre_nuevo ;
	@NotNull(message = "parametros no deben ser nulos")
 	 private Map<String,String> parametros ;
	 
	 private List<Json_mapa> imagenes ;

	 
	 public byte[] Crear_pdf() {
		 
		 Insert_filds id = new Insert_filds();
		 HashMap <String, String> m = new HashMap<String, String> (this.parametros);
		 return id.Insertar(nombre_nuevo, templete, m);
		 
	 	 
	 }
	 
}
@Data
class Json_mapa{
	String Key;
	String Value;
}

@Data
class Json_value <T> {
	String Key;
	T Value;
}

 