package networking;

import java.io.InputStream;
import java.net.*;
import java.util.Date;

public class URLConnectionDemo {
    public static void main(String[] args) throws Exception {
        int c;
        URL myURL = new URI("https://internic.net").toURL();
        URLConnection ucon = myURL.openConnection();
        System.out.println("Content-Type: " + ucon.getContentType());
        System.out.println("Date: " + new Date(ucon.getDate()));
        System.out.println("Length: " + ucon.getContentLengthLong());
        InputStream iStream = ucon.getInputStream();
        while((c = iStream.read()) != -1)
            System.out.print((char) c);
        System.out.println();
    }
}
