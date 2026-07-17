class methodoverloading {
    int z=10;

    void add(int a)
    {
        System.out.println("a+z= "+(a+z));
    }
    void add(int a,String b)
    {
        System.out.println("a+b+z= "+(a+b+z));
    }
    void add(String b,int a)
    {
        System.out.println(" float a+b+z= "+(a+b+z));
    }
    void add(int a,int b,int c)
    {
        System.out.println("a+b+c+z= "+(a+b+c+z));
    }

}
public class Innermethodoverloading {

    public static void main(String[] args) {
        methodoverloading m1=new methodoverloading();
        m1.add(10);
        m1.add(10, 10);
        m1.add(2, 10);
        m1.add(10, 10, 10);

    }
}
