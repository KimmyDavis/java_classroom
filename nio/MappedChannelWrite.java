package nio;

import java.io.*;
import java.nio.*;
import java.nio.channels.*;
import java.nio.channels.FileChannel.*;
import java.nio.file.*;

public class MappedChannelWrite {
    public static void main(String[] args) {
        try(FileChannel fchan = (FileChannel) Files.newByteChannel(Path.of("test.txt"), StandardOpenOption.READ, StandardOpenOption.WRITE, StandardOpenOption.CREATE)){
            MappedByteBuffer mbuf = fchan.map(MapMode.READ_WRITE, 0, 26);
            for(int i = 0; i < 26; i++){
                mbuf.put((byte) ('A' + i));
            }
        } catch(InvalidPathException e){
            System.out.println("Invalid path: " + e);
        } catch(IOException e){
            System.out.println("IO exception: " + e);
            System.exit(1);
        }
    }
}
