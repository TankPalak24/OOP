class A {
    int i = 12;
    int j = 20;

    void sum() {
        System.out.println("i+j= " + (i + j));
    }
}

class B extends A {
    int k = 30;

    void sum() {
        System.out.println("i+j+k= " + (i + j + k));
    }

}

class C extends A {

    int l = 10;

    void sum()

    {
        System.out.println("i+j+l= " + (i + j + l));
    }

}

public class heirarchy {
    public static void main(String[] args) {
        A sum1 = new A();
        B sum2 = new B();
        C sum3 = new C();
        sum1.sum();
        sum2.sum();
        sum3.sum();

    }

}
