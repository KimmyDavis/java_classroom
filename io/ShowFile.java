package io;

import java.io.*;

public class ShowFile {
    public static void main(String[] args) {
        FileInputStream fin;
        int i;

        if(args.length != 1){
            System.out.println("Usage: ShowFile filename");
            return;
        }

        try{
            fin = new FileInputStream(args[0]);
        }catch(FileNotFoundException e){
            System.out.println("File not found!");
            return;
        }

        try{
            do{
                i = fin.read();
                if(i != -1) System.out.print((char) i);
            } while (i != -1);
        } catch(IOException e){
            System.out.println("failed to read");
        }

        try{
            fin.close();
        } catch(IOException e){
            System.out.println("Failed to close the file");
        }
    }
}
