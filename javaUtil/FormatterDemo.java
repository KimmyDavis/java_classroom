package javaUtil;
import java.util.Calendar;
import java.util.Formatter;

public class FormatterDemo {
    public static void main(String[] args) {
        Formatter  fmt = new Formatter();
        fmt.format("A string: %s, a char: %c, a float: %f and time as well: %tj", "Hello world", 'D', .2, Calendar.getInstance());
        System.out.println(fmt);

        // working with dates and positional format specifiers
        System.out.printf("Today is day: %tj of %<tY", Calendar.getInstance());
    }
}
