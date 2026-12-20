package javaUtil.collections;

import java.util.*;

public class ComparatorDemo2 {
    public static void main(String[] args) {
        // using a lambda expression as the comparator
        TreeSet<String> ts = new TreeSet<>((String a, String b) -> b.compareTo(a));
        ts.add("a");
        ts.add("l");
        ts.add("s");
        ts.add("j");
        ts.add("d");
        ts.add("f");
        System.out.println(ts);
    }
}
