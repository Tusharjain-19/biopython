class Counter {
    int count = 0;

    void increment() {
        synchronized (this) {
            count++;
        }
    }
}

class Worker1 extends Thread {
    Counter c;

    Worker1(Counter c) {
        this.c = c;
    }

    public void run() {
        for (int i = 0; i < 1000; i++)
            c.increment();
    }
}

class Worker2 implements Runnable {
    Counter c;

    Worker2(Counter c) {
        this.c = c;
    }

    public void run() {
        for (int i = 0; i < 1000; i++)
            c.increment();
    }
}

public class Program9 {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();
        Thread t1 = new Worker1(c);
        Thread t2 = new Thread(new Worker2(c));
        t1.setPriority(Thread.MAX_PRIORITY);
        t2.setPriority(Thread.MIN_PRIORITY);
        System.out.println("Before start: t1 alive = " + t1.isAlive() + ", t2 alive = " + t2.isAlive());
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println("After join: t1 alive = " + t1.isAlive() + ", t2 alive = " + t2.isAlive());
        System.out.println("Final count = " + c.count);
    }
}
