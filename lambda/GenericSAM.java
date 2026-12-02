package lambda;

interface SomeFunc<T>{
    T func(T o);
}

public class GenericSAM {
    public static void main(String[] args) {
        SomeFunc<String> srtReverse = (str) -> {
            String result = "";
            for(int i = str.length() - 1; i >= 0; i--){
                result += str.charAt(i);
            }
            return result;
        };

        System.out.println("Java reversed is: " + srtReverse.func("Java"));

        SomeFunc<Integer> factorial = (n) -> {
            int result = 1;
            for(int i = n; i > 1; i--){
                result *= i;
            }
            return result;
        };

        System.out.println("3! = " + factorial.func(3));
    }
}
