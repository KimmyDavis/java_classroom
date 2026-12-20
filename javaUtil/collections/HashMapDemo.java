package javaUtil.collections;

import java.util.*;

// just stores keys in any order
public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<String, Double> hm = new HashMap<>();
        hm.put("Kimwera", 123.5);
        hm.put("Davis", 13.5);
        hm.put("Junior", 12.5);
        hm.put("Bobo", 123.4);

        // generating the set view of the map
        Set<Map.Entry<String, Double>> eSet = hm.entrySet();
        for(var em: eSet){
            System.out.println("Name: " + em.getKey() + " Balance: " + em.getValue());
        }

        // updating an element
        Double davisBalance = hm.get("Davis");
        hm.put("Davis", davisBalance + 100);
        System.out.println("Davis' new balance: " + hm.get("Davis"));
    }
}
