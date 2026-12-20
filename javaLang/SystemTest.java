package javaLang;

public class SystemTest {
    public static void main(String[] args) {
        System.Logger myLogger = System.getLogger("logger1");
        System.out.println("vendor: " + System.getProperty("java.vendor"));
        System.out.println("file seperater: " + System.getProperty("file.separator"));
        System.out.println("compiler: " + System.getProperty("java.compiler"));
        System.out.println("path seperator: " + System.getProperty("path.separator"));
        System.out.println("user dir: " + System.getProperty("user.dir"));
        System.out.println("Logger: " + myLogger.getName());
    }
}
