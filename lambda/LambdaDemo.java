package lambda;

interface MyNumber{
    double getValue();
}
public class LambdaDemo {
    public static void main(String[] args) {
        MyNumber myNum = () -> 123.45;
        System.out.println(myNum.getValue());
    }
}
