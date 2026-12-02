package boxing;

public class BoxUnbox {
    public static void main(String[] args) {
        Integer iOb = Integer.valueOf(120);
        int i = iOb.intValue();
        System.out.println(i + " == " + Integer.toBinaryString(iOb));
    }
}
