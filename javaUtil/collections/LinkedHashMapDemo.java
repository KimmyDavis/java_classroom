package javaUtil.collections;

import java.util.*;

// uses insertion order o last access order to iterate throught the map
public class LinkedHashMapDemo {
    public static void main(String[] args) {
        LinkedHashMap<String, Double> lhm = new LinkedHashMap<>();
        lhm.put("Kimwera", 123.5);
        lhm.putFirst("Davis", 13.5);
        lhm.putLast("Junior", 12.5);
        lhm.put("Bobo", 123.4);

        // generating the set view of the map
        Set<Map.Entry<String, Double>> eSet = lhm.entrySet();
        for(var em: eSet){
            System.out.println("Name: " + em.getKey() + " Balance: " + em.getValue());
        }

        // updating an element
        Double davisBalance = lhm.get("Davis");
        lhm.put("Davis", davisBalance + 100);
        System.out.println("Davis' new balance: " + lhm.get("Davis"));
    }
    
}
