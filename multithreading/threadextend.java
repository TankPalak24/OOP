package multithreading;

class MYthread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("thread is running " + i);
        }
    }

}

class MYthread2 extends MYthread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("thread is sleeping " + i);
        }
    }
}

public class threadextend {
    public static void main(String[] args) {
        MYthread mt = new MYthread();
        MYthread2 mt2=new MYthread2();

        mt.run();
        mt2.run();

    }
}