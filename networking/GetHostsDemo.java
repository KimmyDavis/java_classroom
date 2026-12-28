package networking;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class GetHostsDemo {
    public static void main(String[] args) {
        try{
            InetAddress local = InetAddress.getLocalHost();
            System.out.println(local);
            InetAddress mine = InetAddress.getByName("kimweradavis.online");
            System.out.println(mine);
            InetAddress[] goog = InetAddress.getAllByName("vercel.app");
            for(var adr: goog)
                System.out.println(adr);
        } catch(UnknownHostException e){
            System.out.println("Could not resolve the host!");
        }
    }
}
