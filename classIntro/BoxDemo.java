package classIntro;

class Box{
    double length, width, height;
    // constructor
    Box( double l, double w, double h){
        length = l;
        width = w;
        height = h;
    }
    // overloading the constructor
    // no parameters
    Box(){
        length = width = height = -1;
    }
    // single parrameter (cube)
    Box(double len){
        length = width = height = len;
    }

    double volume(){
        return length * width * height;
    }
}

class BoxWeight extends Box{
    double weight;
    BoxWeight(double w, double h, double l, double m){
        // width = w;
        // height = h;
        // length = l;  
        super(l, w, h);
        weight = m;
    }
}

public class BoxDemo {
    public static void main(String[] args) {
        // Box box1 = new Box();
        // box1.width = 100;
        // box1.height = 200;
        // box1.length = 12;
        // double vol = box1.width * box1.height * box1.length;
        // System.out.println("The box volume is: " + vol);

        // after mods
        Box box1 = new Box();
        Box box2 = new Box(5);
        Box box3 = new Box(2, 5, 6);
        System.out.println("The box volumes are: " + box1.volume() + " " + box2.volume() + " " + box3.volume());
    }
}
