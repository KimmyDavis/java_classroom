package io;

import java.io.PrintWriter;

public class PrintWriterDemo {
    public static void main(String[] args) {
        PrintWriter pr = new PrintWriter(System.out, true);
        pr.println("hey");
        pr.println(1.2);

    }
}
