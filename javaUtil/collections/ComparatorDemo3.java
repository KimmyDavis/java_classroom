package javaUtil.collections;

import java.io.IOException;
import java.util.*;

public class ComparatorDemo3 {
    public static void main(String[] args) {
        // using a lambda expression as the comparator with a thenBy
        Comparator<String> lnameComp = (String a, String b) -> a.substring(a.lastIndexOf(' ')).compareToIgnoreCase(b.substring(b.lastIndexOf(' ')));
        Comparator<String> lnameThenFName = lnameComp.thenComparing((String a, String b) -> b.compareToIgnoreCase(a));
        TreeSet<String> ts = new TreeSet<>(lnameThenFName);
        ts.add("Kimwera Davis");
        ts.add("Ainembabazi Praise");
        ts.add("Ssempijja Tony");
        ts.add("Mawanda Pius");
        ts.add("Nalubega Dorah");
        ts.add("Biira Shillah");
        System.out.println(ts);
        Properties sysProps = System.getProperties();

        // experimenting with the legacy properties class
        try{
            sysProps.storeToXML(System.out, "sys props");
        } catch (IOException e){
            System.out.println("Error writing sys props to the given output stream.");
        }
    }
}
