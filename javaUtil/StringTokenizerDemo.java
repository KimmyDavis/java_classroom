package javaUtil;

import java.util.StringTokenizer;

// use of delimeters to process a string
public class StringTokenizerDemo {
    public static void main(String[] args) {
        String myStr = "Name: Score\nDavis: 12\nPaul: 16\nClaudia: 14";
        StringTokenizer st = new StringTokenizer(myStr, ":\n");
        while(st.hasMoreTokens()){
            System.out.print(st.nextToken());
            System.out.print(st.nextToken());
            System.out.println();
        }
    }
}
