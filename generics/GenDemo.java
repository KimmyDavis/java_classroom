package generics;

class Gen<T>{
    T ob;

    Gen(T val){
        ob = val;
    }

    T getOb(){
        return ob;
    }

    String getType(){
        return ob.getClass().getName();
    }
}

public class GenDemo {
    public static void main(String[] args) {
        Gen<Integer> iOb;

        iOb = new Gen<Integer>(12);

        System.out.println("The type is: " + iOb.getType());
        System.out.println("The value is: " + iOb.getOb());
        
        Gen<String> sOb;

        sOb = new Gen<String>("Hello.");

        System.out.println("The type is: " + sOb.getType());
        System.out.println("The value is: " + sOb.getOb());
    }
}
