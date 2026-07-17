class Wish1 implements Runnable {
    public void run() {
        try {
            while (true) {
                System.out.println("GOOD MORNING");
                Thread.sleep(1000);

            }
        } catch (Exception e1) {
            e1.printStackTrace();
        }
    }
}

class Wish2 implements Runnable {
    public void run() {
        try {
            while (true) {
                {
                    System.out.println("GOOD AFTERNOON");
                    Thread.sleep(3000);

                }

            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}

public class goodwish {
    public static void main(String[] args) {
        Wish1 w1 = new Wish1();
        Thread t1 = new Thread(w1);
        t1.start();
        Wish2 w2 = new Wish2();
        Thread t2 = new Thread(w2);
        t2.start();
    }
}