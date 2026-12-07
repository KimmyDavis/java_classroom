package javaLang;

import java.io.Console;
import java.io.IOException;

public class PrimitiveWrappers {
    public static void main(String[] args) {
        Float f = Float.valueOf(12);
        System.out.println(Double.BYTES);
        System.out.println(Double.MAX_EXPONENT);
        System.out.println(Double.MIN_VALUE);
        System.out.println(Double.MAX_VALUE);
        System.out.println(Double.SIZE);
        System.out.println(Double.NEGATIVE_INFINITY);
        System.out.println(Double.NaN);
        System.out.println(Double.TYPE);

        Integer i = Integer.valueOf(1025);
        System.out.println(i.byteValue());
        System.out.println(Integer.toBinaryString(Float.floatToIntBits(12)));

        Character ch = Character.valueOf('a');
        System.out.println((int) Character.MAX_VALUE);
        System.out.println(Character.toTitleCase(ch));
        System.out.println((char) Character.codePointAt("🫒", 1));
        System.out.println(System.console().charset());

        Runtime myRT = Runtime.getRuntime();
        String[] commands = {"notepad", "hey"};
        Process p = null;
        try
        {
            p = myRT.exec(commands);
            p.waitFor();
        } catch(Exception e){
            System.out.println(e);
        }
        System.out.println("The command exited with: " + p.exitValue());

        System.out.println(myRT.freeMemory()/(1024*1024));
        System.out.println(myRT.totalMemory()/(1024*1024));
        System.out.println(Runtime.version());
    }
}
