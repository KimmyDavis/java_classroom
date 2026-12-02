package annotations;
import java.lang.annotation.*;
import java.lang.reflect.*;

@Retention(RetentionPolicy.RUNTIME)
@interface MyAnno{
    String str();
    int val();
}

public class Meta {

    @MyAnno(str = "new annotation", val = 100)
    public static void myMeth(){

        try{
            Class<?> metaClass = Meta.class;
            Method classMeth = metaClass.getMethod("myMeth");
            MyAnno methAnno = classMeth.getAnnotation(MyAnno.class);
            System.out.println("str : " + methAnno.str() + " and val = " + methAnno.val());
        } catch (NoSuchMethodException e){
            System.out.println("The specified name does not correspond to a method of the class.");
        }
    }
    public static void main(String[] args) {
        myMeth();
    }
}
