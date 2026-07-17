class A {
    A()
    {
        System.out.println("hii");
    }
}
class B extends A{
    B()
    {
        super();
        System.out.println("hello");
        
    }

}
public class superconsturctor {

    public static void main(String[] args) {
        B b=new B();
    
    }
}