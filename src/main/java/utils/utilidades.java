package utils;


import java.util.Date;
import java.util.TimeZone;
import java.awt.image.BufferedImage;
import javax.imageio.ImageTranscoder;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.metadata.IIOMetadata;

import org.apache.batik.transcoder.TranscoderInput;

 
import java.io.ByteArrayInputStream;
 
import java.text.SimpleDateFormat;

public class utilidades {
    
    public static String getTimeIso() {
        Date date = new Date(System.currentTimeMillis());
        SimpleDateFormat sdf;
        sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSXXX");
        sdf.setTimeZone(TimeZone.getTimeZone("CET"));
        String text = sdf.format(date);
        return text;
    }

    public static void getBufferrider( byte[] svgfile ){
          BufferedImage[] imagePointer = new BufferedImage[1];

        String css = "svg {" +
        "shape-rendering: geometricPrecision;" +
        "text-rendering:  geometricPrecision;" +
        "color-rendering: optimizeQuality;" +
        "image-rendering: optimizeQuality;" +
        "}";

        TranscoderInput input = new TranscoderInput(new ByteArrayInputStream(svgfile));

        ImageTranscoder t = new ImageTranscoder() {

            @Override
            public IIOMetadata convertImageMetadata(IIOMetadata arg0, ImageTypeSpecifier arg1, ImageWriteParam arg2) {
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'convertImageMetadata'");
            }

            @Override
            public IIOMetadata convertStreamMetadata(IIOMetadata arg0, ImageWriteParam arg1) {
                // TODO Auto-generated method stub
                throw new UnsupportedOperationException("Unimplemented method 'convertStreamMetadata'");
            }
 
        };
     }
    
   
}
