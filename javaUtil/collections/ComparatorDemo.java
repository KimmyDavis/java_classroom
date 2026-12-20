package javaUtil.collections;

import java.util.*;

// a comparator class
class MyComp implements Comparator<String>{
    public int compare(String aStr, String bStr){
        // reversing the natural ordering of strings
        return bStr.compareTo(aStr);
    }
}

public class ComparatorDemo {
    public static void main(String[] args) {
        TreeSet<String> ts = new TreeSet<>(new MyComp());
        ts.add("a");
        ts.add("l");
        ts.add("s");
        ts.add("k");
        ts.add("d");
        ts.add("f");
        System.out.println(ts);
    }
}
