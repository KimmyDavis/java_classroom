package io;

import java.io.*;

public class CopyFile {
    public static void main(String[] args) throws IOException {
        FileInputStream fin = null;
        FileOutputStream fout = null;
        int i;

        if(args.length != 2){
            System.out.println("Usage: CopyFile fileOne fileTwo");
            return;
        }

        try{
            fin = new FileInputStream(args[0]);
            fout = new FileOutputStream(args[1]);

            do{
                i = fin.read();
                if(i != -1) fout.write(i);
            } while(i != -1);
        } catch(IOException e){
            System.out.println("Something went wrong:\n " + e);
        } finally {
            try{
                fin.close();
            } catch (IOException e){
                System.out.println("Failed to close the input file.");
            }
            
            try{
                fout.close();
            } catch (IOException e){
                System.out.println("Failed to close the output file.");
            }
        }
    }
}
