package javaUtil;

import java.util.*;

class TTask extends TimerTask{
    static int count = 0;
    @Override
    public void run() {
        System.out.println(count + ": Did it");
        count++;
    }
}

public class TimerTest {
    public static void main(String[] args) {
        TTask myTTask = new TTask();
        Timer myTimer = new Timer();

        myTimer.schedule(myTTask, 1000, 500);

        try{
            Thread.sleep(5000);
        } catch(InterruptedException e){
            System.out.println("main thread interrupted!!!!");
        }
        myTimer.cancel();
    }
}
