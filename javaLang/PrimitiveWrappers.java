package javaLang;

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
    }
}
