package leb11;

interface Playable {
    void play();

}

class Football implements Playable {
    public void play() {
        System.out.println("play football");
    }
}

class Volleyball implements Playable {
    public void play() {
        System.out.println("play volleyball");
    }
}

class Basketball implements Playable {
    public void play() {
        System.out.println("play basketball");
    }
}

public class play {
    public static void main(String[] args) {
        Football p1 = new Football();
        Volleyball p2 = new Volleyball();
        Basketball p3 = new Basketball();
        p1.play();
        p2.play();
        p3.play();
    }
}