class A {
    void alpha()
    {
        System.out.println("it is a");
    }
}
class B extends A {
    void alpha()
    {
        System.out.println("it is b");
    }
}
class C extends A {
    void alpha()
    {
        System.out.println("it is c");
    }
}
public class dmd {

    public static void main(String[] args) {
        A a=new A();
        B b=new B();
        C c=new C();
        A r;
        r=a;
        r.alpha();
        r=b;
        r.alpha();
        r=c;
        r.alpha();
    }
}