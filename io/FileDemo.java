package io;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Date;

// experimenting with the file class
public class FileDemo {
    public static void main(String[] args) throws IOException {
        File myFile = new File("./", "hello.txt");
        System.out.println("name: " + myFile.getName());
        System.out.println("Hidden: " + myFile.isHidden());
        System.out.println("Usable space on disk: " + myFile.getUsableSpace() / (1024*1024*1024.0) + " GB");
        System.out.println("path: " + myFile.toPath().toAbsolutePath().normalize());
        System.out.printf("Last modified: %tc %n", myFile.lastModified());
        System.out.printf("Created: %tc %n", Date.from(Files.readAttributes(Path.of(myFile.getPath()), BasicFileAttributes.class).creationTime().toInstant()));
    }
}
