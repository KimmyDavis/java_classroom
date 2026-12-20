package javaUtil.collections;

import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> al = new ArrayList<String>();
        al.add("Kimwera");
        al.add("Davis");
        System.out.println(al);
        al.remove(0);
        al.set(0, "Items changed");
        al.addLast("again");al.addFirst("now");
        al.addAll(al);
        System.out.println(al);
        String[] fromal = new String[al.size()];
        fromal = al.toArray(fromal);
        String comp = "";
        for(var str: fromal) comp = comp + str;
        System.out.println(comp);
    }
}