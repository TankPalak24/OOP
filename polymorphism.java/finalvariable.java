class A {
    final int i=10;
}
class B extends A {
    void var()
    {
        i=90; // if i m write int i,that it's not give error
       System.out.println("i= "+i);
       System.out.println(""+super.i);
    }
    
   
}
public class finalvariable {

    public static void main(String[] args) {
        B b=new B();
        b.var();
    }
}

