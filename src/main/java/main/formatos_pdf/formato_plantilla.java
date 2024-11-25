package main.formatos_pdf;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;

import org.apache.pdfbox.pdmodel.common.PDRectangle;
 
import com.helger.commons.io.resource.ClassPathResource;
import com.helger.commons.io.streamprovider.ByteArrayInputStreamProvider;
import com.helger.pdflayout.PDFCreationException;
import com.helger.pdflayout.PageLayoutPDF;
import com.helger.pdflayout.base.IPLRenderableObject;
import com.helger.pdflayout.base.PLColor;
import com.helger.pdflayout.base.PLPageSet;
import com.helger.pdflayout.element.hbox.PLHBox;
import com.helger.pdflayout.element.image.PLImage;
import com.helger.pdflayout.element.image.PLStreamImage;
import com.helger.pdflayout.element.table.EPLTableGridType;
import com.helger.pdflayout.element.table.PLTable;
import com.helger.pdflayout.element.table.PLTableCell;
import com.helger.pdflayout.element.table.PLTableRow;
import com.helger.pdflayout.element.text.PLText;
import com.helger.pdflayout.spec.BorderStyleSpec;
import com.helger.pdflayout.spec.FontSpec;
import com.helger.pdflayout.spec.PreloadFont;
import com.helger.pdflayout.spec.WidthSpec;

public class formato_plantilla {
    private PLPageSet aPS1;
    private PageLayoutPDF aPageLayout;

    public formato_plantilla() throws IOException{
        this.aPageLayout = new PageLayoutPDF ();
        this.aPS1 = new PLPageSet (PDRectangle.A4).setMargin (30);
   
     
    }
    private void Cabezera() throws IOException {
     
        PLImage d= new PLImage (
        ImageIO.read (ClassPathResource.getInputStream ("images/proyecto_logo.png") ),
        750,
        50);
        PLHBox aPageHeader = new PLHBox().setID("pageheader");
        aPageHeader.addColumn( d, WidthSpec. abs(60));
        this.aPS1.setPageHeader(aPageHeader);
        //this.aPageLayout.addPageSet(aPS1);
    }

    public void Celdas(List<String> cabezera,List<List<String>> datos,List<Float> size_fixed) {
        final FontSpec r14b = new FontSpec (PreloadFont.REGULAR_BOLD, 14);
        final FontSpec r10b = new FontSpec (PreloadFont.REGULAR_BOLD, 10);
        PLTable aTable =  null;
 
         if (size_fixed==null  )
        aTable=PLTable.createWithEvenlySizedColumns (cabezera.size()+1)  ;
        else  {
          float [] n = new float[size_fixed.size()];
          for (int i = 0; i < n.length; i++) {
            n[i] = size_fixed.get(i);
          }
          aTable=PLTable. createWithPercentage (n);
        }
       
        aTable.setHeaderRowCount (1);
        aTable.setMargin (1);
 
        ArrayList <PLTableCell> o = new ArrayList<PLTableCell>() ;
        o.add(    new PLTableCell (new PLText ("N°", r14b).setPadding (1) .setFillColor (PLColor.GRAY)));
        cabezera.forEach(s ->{
          o.add(    new PLTableCell (new PLText (s, r14b)));     
        } );
       aTable.addRow( o);     
      
      for (int j = 0; j < datos.size(); j++) {
        List<PLTableCell> a =   datos.get(j).stream().
        map(s->       
               new PLTableCell (new PLText ( s, r10b))
        ). 
        collect(Collectors.toList());
        // AGREGAR COLUMNA ID CON SU ID 
        a.add(0, new PLTableCell (new PLText (  Integer.toString(j) , r10b)));
        aTable.addRow ( a   );      
      }
      EPLTableGridType.FULL.applyGridToTable (aTable, new BorderStyleSpec (PLColor.BLACK, 1));
     this.aPS1.addElement (aTable);
    } 


    public void Imagen( InputStream img  ) throws IOException {
      //  PLHBox aHBox = new PLHBox ();   
        
        
         //HBox.addE(0, new PLImage( ImageIO.read(img)), WidthSpec.abs(100));
        // aHBox.addColumn (   , w, h),);
        BufferedImage  before = ImageIO.read(img);
        //int w = before.getWidth();
        //int h = before.getHeight();
        //BufferedImage after = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        //AffineTransform at = new AffineTransform();
        //at.scale(0.5, 0.5);
        //AffineTransformOp scaleOp = 
         //  new AffineTransformOp(at, AffineTransformOp.TYPE_BILINEAR);
        //after = scaleOp.filter(before, after);

        aPS1.addElement ( new PLImage(before ));
    } 


    public void Add_parrafo(String parafo ,int tam ){

        FontSpec f = new FontSpec(PreloadFont.MONOSPACE, tam);
        PLText texto = new PLText(parafo, f);
        aPS1.addElement (  texto);

    }
    public ByteArrayOutputStream build() throws PDFCreationException, IOException{
        
        //final FontSpec r10 = new FontSpec (PreloadFont.REGULAR, 10);
        Cabezera();
        //aPS1.addElement (new PLText ("Elemento " , r10).setMargin (10, 10));

        this.aPageLayout.addPageSet (this.aPS1);
       ByteArrayOutputStream b = new ByteArrayOutputStream();
        this.aPageLayout.renderTo(b);
       // b.flush();
        return b;
    }

}
