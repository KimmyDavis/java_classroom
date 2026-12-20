package javaUtil.collections;

import java.util.LinkedList;

public class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<Integer> ll = new LinkedList<>();
        ll.add(12);
        ll.add(2);
        ll.push(13);
        System.out.println(ll);
        int pp = ll.poll();
        System.out.println(pp);
        System.out.println(ll);
        pp = ll.pop();
        System.out.println(pp);
        System.out.println(ll);
        ll.offer(100);
        System.out.println(ll);
        ll.offerFirst(200);
        System.out.println(ll);
        ll.offerLast(300);
        System.out.println(ll);
        pp = ll.peek();
        System.out.println(pp);
        System.out.println(ll);
        pp = ll.peekFirst();
        System.out.println(pp);
        System.out.println(ll);
        pp = ll.peekLast();
        System.out.println(pp);
        System.out.println(ll);
    }
}
