class A {
    void colour()
    {
        System.out.println("it is red");
    }
}
class B extends A{
    void colour()
    {
        super.colour();
        System.out.println("it is black");
        
    }
}
public class supermethod {

    public static void main(String[] args) {
        B b=new B();
        b.colour();
    }
}
