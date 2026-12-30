interface A {

    int a = 10;

    void display1();

}

interface A1 extends A {
    int b = 20;

    void display2();

}

interface A2 extends A {

    int c = 30;

    void display3();
}

interface A12 extends A1, A2 {

    int d = 40;

    void display4();

}

class B implements A12 {
    int e = 50;

    public void display1() {
        System.out.println("it is class A");
    }

    public void display2() {
        System.out.println("it is A1");
    }

    public void display3() {
        System.out.println("it is A2");
    }

    public void display4() {
        System.out.println("it is A12");
    }

}

public class displaytotal {
    public static void main(String[] args) {
        B obj = new B();
        obj.display1();
        obj.display2();
        obj.display3();
        obj.display4();

    }

}