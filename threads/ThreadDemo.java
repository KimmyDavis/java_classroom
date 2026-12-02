package threads;

class NewThread implements Runnable{
    Thread t;
     NewThread(){
        t = new Thread(this, "demo thread");
        System.out.println("This is the child thread: " + t);
     }

     // entry point of the thread
     public void run(){
        try{
            for(int i = 5; i > 0; i--){
                System.out.println("Child thread: " + i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e){
            System.out.println("Child interrupted: " + e);
        }
        System.out.println("Child thread exiting.");
     }
}

public class ThreadDemo {
    public static void main(String[] args) {
        NewThread nt = new NewThread();

        nt.t.start();
        try{
            for(int i = 5; i > 0; i--){
                System.out.println("Main thread: " + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e){
            System.out.println("Main interrupted: " + e);
        }
        System.out.println("Main thread exiting.");
    }
}
