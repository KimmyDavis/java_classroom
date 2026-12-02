package lambda;

interface MyMeth<T>{
    boolean func(T v1, T v2);
}

class HighTemp{
    private int hTemp;
    HighTemp(int ht){
        hTemp = ht;
    }

    boolean isLess(HighTemp otherTemp){
        return hTemp < otherTemp.hTemp;
    }

}

public class MethodRef {
    static <T> int counter(T[] vals, MyMeth<T> f, T v){
        int total = 0;
        for(int i = 0; i < vals.length; i++){
            if(f.func(vals[i], v)) total++;
        }
        return total;
    }
    public static void main(String[] args) {
        HighTemp[] vals = {new HighTemp(12), new HighTemp(9), new HighTemp(16), new HighTemp(22)};

        int l13 = counter(vals, HighTemp::isLess, new HighTemp(13));
        System.out.println(l13);
    }
}
