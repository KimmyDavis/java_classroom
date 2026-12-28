package javaUtil;

import java.util.Scanner;

// summing up all the numbers in a string using Scanner
public class ScannerDemo {
    public static void main(String[] args) {
        try(Scanner myTextScan = new Scanner("1 means I have 2 numbers and 3 to 4 words.")){
            double sum = 0.0;
            while(myTextScan.hasNext()){
                if(myTextScan.hasNextDouble()){
                    sum += myTextScan.nextDouble();
                } else {
                    // ignore any other character
                    myTextScan.next();
                }
            }
            System.out.println("The numbers in the given string sum upto: " + sum);
        }
    }
}
