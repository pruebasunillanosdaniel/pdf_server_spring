package main.types;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.micrometer.common.lang.NonNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import main.pdf.Insert_filds;

@Getter
@Setter
@Data
public class Json_pdf<T> {
	@NonNull
	@NotBlank(message = "templete no deben ser vacio")
	private String templete;
	@NonNull
	@NotBlank(message = "nombre_nuevo no deben ser vacio")
	private String nombre_nuevo;
	@NotNull(message = "parametros no deben ser nulos")
	private Map<String, String> parametros;

	private List<Json_mapa> imagenes;
	@NonNull
	@NotBlank(message = "bucket no deben ser vacio")
	private String bucket;

	@NonNull
	@NotBlank(message = "usuario no deben ser vacio")
	private String usuario;





	
}

@Data
class Json_mapa {
	String Key;
	String Value;
}

@Data
class Json_value<T> {
	String Key;
	T Value;
}
