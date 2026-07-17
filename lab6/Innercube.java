package lab6;
import java.util.Scanner;
class cube {
    double height;
    double width;
    double depth;



    void setter(double h,double w,double d)
    {
        height=h;
        width=w;
        depth=d;
    }
    double getter()
    {
return height*width*depth;
    }
}
public class Innercube {
public static void main(String[] args) {
    cube c1=new cube();
    cube c2=new cube();

    Scanner sc=new Scanner(System.in);

    c1.setter(10,10,10);
    c2.setter(20,20,20);

    System.out.println("enter volume for cube 1=");
    System.out.println(" "+c1.getter());
 
    System.out.println("enter volume fore cube 2= ");
    System.out.println(" "+c2.getter());

}
    
}

