package javaUtil.collections;

import java.util.*;

// stores entrys in sorted ascending key order
public class TreeMapDemo {
    public static void main(String[] args) {
        TreeMap<String, Double> tm = new TreeMap<>();
        tm.put("Kimwera", 123.5);
        tm.put("Davis", 13.5);
        tm.put("Junior", 12.5);
        tm.put("Bobo", 123.4);

        // generating the set view of the map
        Set<Map.Entry<String, Double>> eSet = tm.entrySet();
        for(var em: eSet){
            System.out.println("Name: " + em.getKey() + " Balance: " + em.getValue());
        }

        // updating an element
        Double davisBalance = tm.get("Davis");
        tm.put("Davis", davisBalance + 100);
        System.out.println("Davis' new balance: " + tm.get("Davis"));
    }
}
