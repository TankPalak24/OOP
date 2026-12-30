 package multithreading;
 class MULTIPLICATION {
    synchronized void multi(int n) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("" + (i * n));
        }
        try {
            Thread.sleep(5000);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class Thread1 extends Thread {
    MULTIPLICATION m1;

    Thread1(MULTIPLICATION m1) {
        this.m1 = m1;

    }

    public void run() {
        m1.multi(5);
    }

}

class Thread2 extends Thread {
    MULTIPLICATION m2;

    Thread2(MULTIPLICATION m2) {
        this.m2 = m2;
    }

    public void run() {
        m2.multi(10);
    }
}

public class threadsynchro {
    public static void main(String[] args) {
        MULTIPLICATION m = new MULTIPLICATION();
        Thread1 t1 = new Thread1(m);
        Thread2 t2 = new Thread2(m);
        t1.start();
        t2.start();
    }
}