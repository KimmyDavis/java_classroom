package networking;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.UnknownHostException;

public class Whois {
    public static void main(String[] args) {
        int c;
        try(Socket sc = new Socket("whois.internic.com", 43)){
            InputStream in = sc.getInputStream();
            OutputStream out = sc.getOutputStream();
            byte[] buf = "google.com\n".getBytes();
            out.write(buf);
            while ((c = in.read()) != -1 && ((char) c != '>')) {
                System.out.print((char) c);
            }
        } catch(UnknownHostException e){
            System.out.println("Unkown host " + e);
        } catch(IOException e){
            System.out.println("IO exception " + e);
        }
    }
}
