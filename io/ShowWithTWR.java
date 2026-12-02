package io;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ShowWithTWR {
    public static void main(String[] args) {
        int i;

        if(args.length != 1){
            System.out.println("Usage: ShowFile filename");
            return;
        }

        try(FileInputStream fin = new FileInputStream(args[0])){
            try{
                do{
                    i = fin.read();
                    if(i != -1) System.out.print((char) i);
                } while (i != -1);
            } catch(IOException e){
                System.out.println("failed to read");
            }
        }catch(FileNotFoundException e){
            System.out.println("File not found!");
            return;
        }catch(IOException e){
            System.out.println("I/O issue: " + e);
            return;
        }
    }
}
