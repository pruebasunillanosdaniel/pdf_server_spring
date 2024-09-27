import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.apache.pdfbox.pdmodel.PDDocument;

import com.helger.pdflayout.PDFCreationException;

import main.pdf.Insert_filds;
import main.request.Reportes_json;

public class TestClass {
    
    public void TestBasico(){

        	Reportes_json r =new Reportes_json();
		Map<String,Float> f =new HashMap<String,Float> ();
	 
		r.setCabezera(Arrays.asList("Mujeres"," Hombres"));
		r.setTitulo("Reportes de hombres y mujeres");
		r.setDatos(new ArrayList(Arrays.asList(Arrays.asList(12f,12f),Arrays.asList(22f,62f) ) ));
		
		PDDocument doc;
		try {
			r.crear_informe_basico().toByteArray();
			doc = Insert_filds.Get_documeto_bytes(r.crear_informe_basico().toByteArray());
			doc.save("test.pdf");
		} catch (IllegalArgumentException e) { 
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (NoSuchFieldException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SecurityException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (PDFCreationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
    }
    }
