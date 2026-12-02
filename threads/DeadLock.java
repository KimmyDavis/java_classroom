package threads;

class A{
    synchronized void foo(B b){
        String name = Thread.currentThread().getName();
        System.out.println(name + " entered A.foo");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e){
            System.out.println("foo interrupted.");
        }

        System.out.println("Attempting to call b.last");
        b.last();
    }

    synchronized void last(){
        System.out.println("In A.last");
    }
}

class B{
    synchronized void bar(A a){
        String name = Thread.currentThread().getName();
        System.out.println(name + " entered B.bar");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e){
            System.out.println("bar interrupted.");
        }

        System.out.println("Attempting to call a.last");
        a.last();
    }

    synchronized void last(){
        System.out.println("In B.last");
    }
}

public class DeadLock implements Runnable {
    A a = new A();
    B b = new B();
    Thread t;

    DeadLock(){
        Thread.currentThread().setName("MainThread");
        t = new Thread(this, "RacingThread");
    }

    void deaclockStart(){
        t.start();
        a.foo(b);
        System.out.println("Back to the main thread.");
    }

    public void run(){
        b.bar(a);
        System.out.println("Back to the racing thread.");
    }

    public static void main(String[] args) {
        DeadLock dl = new DeadLock();
        dl.deaclockStart();
    }
}
