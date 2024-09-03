package utils;


import java.util.Date;
import java.util.TimeZone;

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
}
