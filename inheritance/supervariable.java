class A {
    
        int i=10;

}
class B extends A{
       int i=20;
       void var()
       {
        System.out.println("super.i= "+super.i);
         System.out.println("i= "+i);
       }
}
public class supervariable {

    public static void main(String[] args) {
        B b=new B();
        b.var();
    }
}