package javaUtil.collections;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

public class PropertiesDemo {
    public static void main(String[] args) throws IOException {
        Properties phonebook = new Properties();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in, System.console().charset()));
        String name, number;
        FileInputStream fin = null;
        boolean modified = false;

        try {
            fin = new FileInputStream("phonebook.dat");
        } catch(FileNotFoundException e){
            // ignore
        }
        try{
            if(fin != null){
                phonebook.load(fin);
                fin.close();
            }
        } catch(IOException e){
            System.out.println("Failed to load phonebook file");
        }
        

        do {
            System.out.print("Name (quit to exit): ");
            name = br.readLine();
            if(name.equals("quit")) continue;
            System.out.print("Phone number: ");
            number = br.readLine();
            phonebook.put(name, number);
            modified = true;
        } while(!name.equals("quit"));

        if(modified){
            FileOutputStream fout = new FileOutputStream("phonebook.dat");
            phonebook.store(fout, "Phone book");
            fout.close();
        }

        phonebook.storeToXML(System.out, "My phonebook");
    }
}
