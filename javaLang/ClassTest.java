package javaLang;

public class ClassTest {
    public static void main(String[] args) {
        for(var an: System.class.getAnnotations()){
            System.out.println(an);
        }
    }
}
