package nio;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.*;
import java.nio.file.*;

public class ExplicitChannelRead {
    public static void main(String[] args) {
        int count;
        Path filepath = null;
        try{
            filepath = Path.of("test.txt");
        } catch (InvalidPathException e){
            System.out.println("The path given is invalid.");
            return;
        }

        try(SeekableByteChannel fchan = Files.newByteChannel(filepath)){
            ByteBuffer mBuf = ByteBuffer.allocate(128);

            do{
                count = fchan.read(mBuf);

                if(count != -1){
                    mBuf.rewind();

                    for(int i= 0; i < count; i++){
                        System.out.printf("%c", (char) mBuf.get());
                    }
                }
            } while(count != -1);
            System.out.println();
        } catch(IOException e){
            System.out.println("IO exception: " + e);
        }
    }
}
