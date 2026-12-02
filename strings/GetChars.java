package strings;

public class GetChars {
    public static void main(String[] args) {
        String text = "this is some test string by Davis";
        int start = text.length() - 5, end = text.length();
        char[] extract = new char[end - start];
        text.getChars(start, end, extract, 0);
        System.out.println(extract);
        System.out.println(text.toCharArray()[0]);
        System.out.println(text.substring(text.indexOf('D'), text.lastIndexOf('s') + 1));
        System.out.println(text.replace("Dav", "Lew"));

        StringBuffer sb = new StringBuffer("Kimwera");
        sb.ensureCapacity(50);
        System.out.println(sb.capacity() + " " + sb.length() + sb.charAt(6));
    }
}
