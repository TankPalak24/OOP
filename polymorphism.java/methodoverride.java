class A {
    void alpha()
    {
        System.out.println("it is a");
    }
}
class B extends A {
    void alpha()
    {
        super.alpha();
        System.out.println("it is b");
    }
}
class C extends A {
    void alpha()
    {
        System.out.println("it is c");
    }
}
public class methodoverride {

    public static void main(String[] args) {
        A a=new A();
        B b=new B();
        C c=new C();
        
        b.alpha();
        c.alpha();
    }
}