package mypack;

class Balance{
    String name;
    double bal;

    Balance(String n, double b){
        name = n;
        bal = b;
    }

    void show(){
        System.out.print("--> ");
        System.out.println(name + " : $" + bal);
    }
}

public class AccountBalance {
    public static void main(String[] args) {
        Balance[] current = new Balance[3];

        current[0] = new Balance("Peter", 123.23);
        current[1] = new Balance("John", 157.32);
        current[2] = new Balance("MAtt", 124.46);

        for (Balance x : current) {
            x.show();
        }
    }
}
