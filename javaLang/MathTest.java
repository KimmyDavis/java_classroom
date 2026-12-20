package javaLang;

public class MathTest {
    public static void main(String[] args) {
        System.out.println(Math.ceilMod(5, 10));
        System.out.println(Math.nextUp(5.4));
        System.out.println(Math.nextAfter(Math.nextUp(5.4), 6));
        System.out.println(Math.ulp(3));
        System.out.println(Math.toDegrees(Math.PI));
        System.out.println(Math.toRadians(90));
    }
}
