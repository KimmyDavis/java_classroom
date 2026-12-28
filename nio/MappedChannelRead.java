package nio;

import java.io.*;
import java.nio.*;
import java.nio.channels.*;
import java.nio.file.*;

public class MappedChannelRead {
    public static void main(String[] args) {
        long size;
        try(FileChannel fchan = (FileChannel) Files.newByteChannel(Path.of("test.txt"))){
            size = fchan.size();
            MappedByteBuffer mbuf = fchan.map(FileChannel.MapMode.READ_ONLY, 0, size);
            for(int i = 0; i < size; i++){
                System.out.print((char) mbuf.get());
            }
        } catch(InvalidPathException e){
            System.out.println("Invalid file path" + e);
        } catch(IOException e){
            System.out.println("IO exception" + e);
        }
    }
}
