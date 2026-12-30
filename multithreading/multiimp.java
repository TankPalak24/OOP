package multithreading;

class Mth1 extends Thread {
    public void run() {
        for (int i = 1; i <= 4; i++) {
            System.out.println("hello");
        }
    }
}

class Mth2 extends Thread {
    public void run() {
        for (int i = 1; i <= 4; i++) {
            System.out.println("hi");
        }
    }

}

public class multiimp {
    public static void main(String[] args) {
        Mth1 m1 = new Mth1();
        Mth2 m2 = new Mth2();
        m1.run();
        m2.run();
    }
}