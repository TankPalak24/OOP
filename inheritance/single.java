class A {
    int i=12;
    int j=20;
    void sum()
    {
        System.out.println("i+j= "+(i+j));
    }
}
class B extends A
{
    int k=30;
    void sum()
    {
        System.out.println("i+j+k= "+(i+j+k));
    }

    
}
public class single {
public static void main(String[] args) {
    A sum1=new A();
    B sum2=new B();
    sum1.sum();
    sum2.sum();
    

}
    
}
