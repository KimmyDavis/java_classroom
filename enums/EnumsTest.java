package enums;

enum Weekdays{
    Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday
}

public class EnumsTest {
    public static void main(String[] args) {
        System.err.println(Weekdays.valueOf("Tuesday"));
        
    }
}
