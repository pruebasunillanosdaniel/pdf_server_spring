package main.request;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.helger.pdflayout.PDFCreationException;

import graficos.PieChar_servidor;
import io.micrometer.common.lang.NonNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import main.formatos_pdf.formato_plantilla;


@Getter
@Setter
@Data
public class Reportes_json {
  	@NotNull(message = "Datos no enviados correctamente")
	private List< List<String>> datos;
	@NotNull(message = "cabezera no enviados correctamente")
	private List<  String> cabezera;
	@NotNull(message = "titulo no enviados correctamente")
	@NotBlank(message = "titulo no enviados correctamente")
	private String titulo;
	@NotBlank(message = "tipo no enviados correctamente")
	@NotNull(message = "tipo no enviados correctamente")
	private String tipo;

	private String password;


	 
}
