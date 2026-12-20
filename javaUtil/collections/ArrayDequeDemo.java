package javaUtil.collections;

import java.util.ArrayDeque;

public class ArrayDequeDemo {
    public static void main(String[] args) {
        // creates a double ended queue
        ArrayDeque<Integer> adq = new ArrayDeque<>();
        adq.push(1);
        adq.push(2);
        adq.push(3);
        adq.push(4);
        adq.push(5);
        adq.push(6);
        System.out.println("Popping the DE queue");
        while (adq.peek() != null) {
            System.out.print(adq.pop() + " ");
        }
        System.out.println();
    }
}
