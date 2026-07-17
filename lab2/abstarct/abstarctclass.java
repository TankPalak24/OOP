abstract class A {
    A(int i)
    {

       System.out.println("i= "+i); 
    }
}
class B extends A{
    B(int i)
    {
        super(10);
        System.out.println("i= "+i);
        
    }

}
public class abstarctclass {

    public static void main(String[] args) {
        B b=new B(20);
        
        
    }
}