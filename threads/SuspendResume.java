package threads;

class NewThread implements Runnable{
    String name;
    Thread t;
    boolean suspendFlag;

    NewThread(String name){
        this.name = name;
        t = new Thread(this, name);
        suspendFlag = false;
    }

    public void run(){
        try{
            for(int i = 15; i > 0; i--){
                System.out.println(name + " showing: " + i);
                    Thread.sleep(200);
                    synchronized(this){
                        while (suspendFlag) {
                            wait();
                        }
                    }
            } 
        } catch (InterruptedException e){
                System.out.println(name + " interrupted.");
            }
        System.out.println("exiting " + name);
    }

    synchronized void mysuspend(){
        suspendFlag = true;
    }

    synchronized void myresume(){
        suspendFlag = false;
        notify();
    }
}

public class SuspendResume {
    public static void main(String[] args) {
        NewThread n1 = new NewThread("new 1");
        NewThread n2 = new NewThread("new 2");

        n1.t.start();
        n2.t.start();

        try{
            Thread.sleep(1000);
            n1.mysuspend();
            System.out.println("suspending the first one");
            Thread.sleep(1000);
            n1.myresume();
            System.out.println("resuming the first one");
            n2.mysuspend();
            System.out.println("suspending the second one");
            Thread.sleep(1000);
            n2.myresume();
            System.out.println("resuming the second one");

        } catch (InterruptedException e){
            System.out.println("Main thread interrupted.");
        }

        try{
            System.out.println("Waiting for the child threads to finish.");
            n1.t.join();
            n2.t.join();
        } catch (InterruptedException e){
            System.out.println("Interrupted while waiting for the child threads.");
        }
        System.out.println("Exiting main.");
    }
}
