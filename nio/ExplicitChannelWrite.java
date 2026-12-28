package nio;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;

public class ExplicitChannelWrite {
    public static void main(String[] args) {
        try(FileChannel fchan = (FileChannel) Files.newByteChannel(Path.of("test.txt"), StandardOpenOption.WRITE, StandardOpenOption.CREATE)){
            ByteBuffer mbuf = ByteBuffer.allocate(26);
            for(int i = 0; i < 26; i++){
                mbuf.put((byte) ('a' + i));
            }
            mbuf.rewind();
            fchan.write(mbuf);
        } catch(InvalidPathException e){
            System.out.println("Invalid path: " + e);
        } catch(IOException e){
            System.out.println("IO exception: " + e);
            System.exit(1);
        }
    }
}
