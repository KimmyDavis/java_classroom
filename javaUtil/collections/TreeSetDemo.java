package javaUtil.collections;

import java.util.TreeSet;

public class TreeSetDemo {
    public static void main(String[] args) {
        // stores items in sorted order
        TreeSet<String> ts = new TreeSet<>();
        ts.add("x");
        ts.add("s");
        ts.add("f");
        ts.add("b");
        ts.add("g");
        ts.add("M");
        ts.add("i");
        ts.add("r");
        System.out.println(ts);
    }
}
