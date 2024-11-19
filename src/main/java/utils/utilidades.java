package utils;


import java.util.Date;
import java.util.TimeZone;

import javax.imageio.ImageTranscoder;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.metadata.IIOMetadata;

import org.apache.batik.transcoder.TranscoderInput;

import java.io.FileInputStream;
import java.io.IOException;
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

    public static void getBufferrider(){
         try {

        TranscoderInput input = new TranscoderInput(new FileInputStream(svgFile));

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
        t.setTranscodingHints(transcoderHints);
        t.transcode(input, null);
    }
    catch (TranscoderException ex) {
        // Requires Java 6
        ex.printStackTrace();
        throw new IOException("Couldn't convert " + svgFile);
    }
    } 
}
