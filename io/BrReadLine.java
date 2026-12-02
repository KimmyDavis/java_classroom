package io;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class BrReadLine {
    public static void main(String[] args) throws IOException {
        String line;
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in, System.console().charset()));

        System.out.println("Enter 'quit' to stop");
        do{
            line = br.readLine();
            System.out.println("You entered: " + line);
        } while (!line.equals("quit"));
    }
}
