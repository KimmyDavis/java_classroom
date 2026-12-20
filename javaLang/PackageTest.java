package javaLang;

public class PackageTest {
    public static void main(String[] args) {
        for(var pkg: Package.getPackages()){
            System.out.println(pkg.getName() + " ----> " + pkg.getClass().getName());
        }
    }
}
