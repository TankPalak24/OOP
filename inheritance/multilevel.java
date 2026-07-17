class A  {
    int i=10;
    int j=10;
    void sum()
    {
        System.out.println("i+j= "+(i+j));
    }
}
class B extends A {
    int k=10;
    void sum()
    {
        System.out.println("i+j+k= "+(i+j+k));
    }
}
class C extends B
{
    int l=10;
    void sum()
    {
        System.out.println("i+j+k+l= "+(i+j+k+l));
    }
}
public class multilevel {

    public static void main(String[] args) {
        A sum1=new A();
        B sum2=new B();
        C sum3=new C();
        sum1.sum();
        sum2.sum();
        sum3.sum();
    }
}