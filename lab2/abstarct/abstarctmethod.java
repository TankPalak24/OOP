abstract class A {
    abstract void sum();
    {
      System.out.println("it is a class");
    }
    
}
class B extends A{
    void sum()
    {
       System.out.println("it is b class");
    }
}
public class abstarctmethod {

    public static void main(String[] args) {
        B b=new B();
        b.sum();

    }
}
