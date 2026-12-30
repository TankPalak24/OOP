interface Car {
    void MoveForward();

    void MoveBackward();

    void MoveLeft();

    void MoveRight();

    void ApplyBreak();
}

class Swift implements Car {
    public void MoveForward() {
        System.out.println("swift is moved forward");
    }

    public void MoveBackward() {
        System.out.println("swift is moved backward");
    }

    public void MoveLeft() {
        System.out.println("swift is moved left");
    }

    public void MoveRight() {
        System.out.println("swift is moved right");
    }

    public void ApplyBreak() {
        System.out.println("applied break");
    }
}

class Thar implements Car {
    public void MoveForward() {
        System.out.println("swift is moved forward");
    }

    public void MoveBackward() {
        System.out.println("thar is moved backward");
    }

    public void MoveLeft() {
        System.out.println("thar is moved left");
    }

    public void MoveRight() {
        System.out.println("thar is moved right");
    }

    public void ApplyBreak() {
        System.out.println("applied break");
    }
}

public class car {
    public static void main(String[] args) {
        Swift c1 = new Swift();
        Thar c2 = new Thar();
        System.out.println("CAR 1");
        c1.MoveForward();
        c1.MoveBackward();
        c1.MoveLeft();
        c1.MoveRight();
        c1.ApplyBreak();
        System.out.println("CAR 2");
        c2.MoveForward();
        c2.MoveBackward();
        c2.MoveLeft();
        c2.MoveRight();
        c2.ApplyBreak();
    }
}
