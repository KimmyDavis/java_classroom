public class Example {
    public static void main(String[] args) {
        int[] monthdays = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        // int[] monthdays = new int[12];
        // monthdays[0] = 31;
        // monthdays[1] = 28;
        // monthdays[2] = 31;
        // monthdays[3] = 30;
        // monthdays[4] = 31;
        // monthdays[5] = 30;
        // monthdays[6] = 31;
        // monthdays[7] = 31;
        // monthdays[8] = 30;
        // monthdays[9] = 31;
        // monthdays[10] = 30;
        // monthdays[11] = 31;
        var var = 1;
        byte a = 64, b;
        b = (byte) (a << 2);
        boolean rained = false;
        System.out.println("This is a simple java program: " + b);

        outer: for(var m: monthdays){
            System.out.println("the month is: " + m);
            for(int i = 0; i < m; i++){
                System.out.println("we have this");
                if(i == 10) continue outer;
                System.out.println("and this");
            }
            System.out.println("then space");
        }
    }
}
