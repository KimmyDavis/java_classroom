package threads;

class Q{
    int n;
    boolean valueSet = false;

    Q(int n){
        this.n = n;
    }

    synchronized void put(int n){
        while (valueSet) {
            try {
                wait();
            } catch(InterruptedException e){
                System.out.println("Caught interrupt: " + e);
            }
        }
        this.n = n;
        valueSet = true;
        System.out.println("Put: " + n);
        notify();
    }

    synchronized void get(){
        while (!valueSet) {
            try {
                wait();
            } catch(InterruptedException e){
                System.out.println("Caught interrupt: " + e);
            }
        }
        valueSet = false;
        System.out.println("Got: " + n);
        notify();
    }
}

class Producer implements Runnable{
    Q q;
    Thread t;

    Producer(Q q){
        this.q = q;
        this.t = new Thread(this, "Producer.");
    }

    public void run(){
        int n = 0;
        while (true) {
            q.put(n++);
        }
    }
}

class Consumer implements Runnable{
    Q q;
    Thread t;

    Consumer(Q q){
        this.q = q;
        this.t = new Thread(this, "Consumer.");
    }

    public void run(){
        while (true) {
            q.get();
        }
    }
}

public class PC {
    public static void main(String[] args) {
        Q q = new Q(0);
        Producer p = new Producer(q);
        Consumer c = new Consumer(q);

        p.t.start();
        c.t.start();

        System.out.println("Press ctrl + C to exit.");
    }
}
