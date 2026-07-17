class A {
    int i=10;
    int j=10;
    void sum()
    {
        System.out.println("i+j= "+(i+j));
    }
}
class B extends A {
   B(int a,int b)
   {
    
    super.sum();
    super.i=a;
    super.j=b;
   }
    void sum()
    {
System.out.println(""+super.i);
System.out.println(""+super.j);
    }
    
}
public class superdotaccess {

    public static void main(String[] args) {
        A a=new A();
        B b=new B(10, 10);
        b.sum();
    }

}