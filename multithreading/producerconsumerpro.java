 package multithreading;
 class Buffer {
    String data;
    boolean value = false;

    synchronized void produce(String x) {
        while (value) {
            try {
                wait();
            } catch (Exception e) {

            }
        }
        data = x;
        System.out.println("" + data);
        value = true;
        notify();
    }

    synchronized void consume() {
        while (!value) {
            try {
                wait();
            } catch (Exception e) {

            }

        }
        System.out.println(data);
        value = false;
        notify();

    }
}

class Producer extends Thread {
    Buffer b1;

    Producer(Buffer b1) {
        this.b1 = b1;

    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            b1.produce("it is first thread"+i);
        }
    }
}

class Consumer extends Thread {
    Buffer b2;

    Consumer(Buffer b2) {
        this.b2 = b2;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            b2.consume();
        }
    }
}

public class producerconsumerpro {
    public static void main(String[] args) {
        Buffer b = new Buffer();
        Producer p1 = new Producer(b);
        Consumer c1 = new Consumer(b);
        p1.start();
        c1.start();
    }
}