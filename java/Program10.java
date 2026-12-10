class MyThread extends Thread {
    private volatile boolean suspended = false;
    private volatile boolean stopped = false;

    MyThread(String name) {
        super(name);
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            synchronized (this) {
                while (suspended && !stopped) {
                    try {
                        wait();
                    } catch (InterruptedException e) { }
                }
            }
            if (stopped) {
                System.out.println(getName() + " stopped");
                return;
            }
            System.out.println(getName() + " : " + i);
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) { }
        }
    }

    synchronized void mySuspend() {
        suspended = true;
    }

    synchronized void myResume() {
        suspended = false;
        notify();
    }

    synchronized void myStop() {
        stopped = true;
        notify();
    }
}

public class Program10 {
    public static void main(String[] args) throws InterruptedException {
        MyThread t1 = new MyThread("T1");
        MyThread t2 = new MyThread("T2");
        MyThread t3 = new MyThread("T3");
        t1.setPriority(Thread.MIN_PRIORITY);
        t2.setPriority(Thread.NORM_PRIORITY);
        t3.setPriority(Thread.MAX_PRIORITY);
        System.out.println("Before start: " + t1.getState() + " " + t2.getState() + " " + t3.getState());
        t1.start();
        t2.start();
        t3.start();
        Thread.sleep(100);
        System.out.println("While running: " + t1.getState() + " " + t2.getState() + " " + t3.getState());
        t1.mySuspend();
        System.out.println("T1 suspended");
        Thread.sleep(500);
        System.out.println("T1 resumed");
        t1.myResume();
        System.out.println("T2 stop requested");
        t2.myStop();
        t1.join();
        t2.join();
        t3.join();
        System.out.println("After end: " + t1.getState() + " " + t2.getState() + " " + t3.getState());
    }
}
