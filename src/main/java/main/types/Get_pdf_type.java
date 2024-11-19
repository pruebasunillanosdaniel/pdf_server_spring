package main.types;

import io.micrometer.common.lang.NonNull;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class Get_pdf_type {
	private String bucketkey;
	private String userid;
	private String bucket;
}
