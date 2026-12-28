package networking;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class UDPServer {
    public static int serverPort = 998;
    public static int clientPort = 999;
    public static DatagramSocket ds;
    public static int packet_size = 1024;
    public static byte[] buffer = new byte[packet_size];

    public static void theServer() throws IOException {
        int pos = 0;
        while(true){
            int c = System.in.read();
            switch (c) {    
                case -1:
                    System.out.println("Server quits!");
                    ds.close();
                    return;
                case '\n':
                    ds.send(new DatagramPacket(buffer, pos, InetAddress.getLocalHost(), clientPort));
                    pos = 0;
                    break;
                case '\r':
                    break;
                default:
                    buffer[pos++] = (byte) c;
                    break;
            }
        }
    }
    public static void theClient() throws IOException {
        while(true){
            DatagramPacket p = new DatagramPacket(buffer, buffer.length);
            ds.receive(p);
            System.out.println(new String(p.getData(), 0, p.getLength()));
        }
    }
    public static void main(String[] args) throws IOException {
        if(args.length == 1){
            ds = new DatagramSocket(serverPort);
            theServer();
        } else {
            ds = new DatagramSocket(clientPort);
            theClient();
        }
    }
}
