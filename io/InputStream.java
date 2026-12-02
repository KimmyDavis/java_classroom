package io;

import java.io.*;

public class InputStream {
    // Console con = System.console();
    public static void main(String[] args) throws IOException {
        char c;
        
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in, System.console().charset()));
            do{
                c = (char) br.read();
                System.out.println(c);
            } while (c != 'q');
    }
}
