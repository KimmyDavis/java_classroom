package exceptions;

public class ExptionsDemo {
    static void demoProc(){
        NullPointerException e = new NullPointerException("top level");
        e.initCause(new ArithmeticException("cause"));
        throw e;
    }
    public static void main(String[] args) {
        try{
            demoProc();
        } catch (NullPointerException e){
            System.out.println("Caught: " + e);
            System.out.println("Caused by: " + e.getCause());
        }
    }
    
}
