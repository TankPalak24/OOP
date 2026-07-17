package lab8;
import java.util.Scanner;
class area{
   static final double PI=3.14159;
   double circlearea(double radius)
   {
      return radius*radius*PI;
   }
}
public class circle
{
   public static void main(String[] args) {
      area c1=new area();
      Scanner sc=new Scanner(System.in);
      System.out.println("enter r= ");
      double radius=sc.nextDouble();      
      double a=c1.circlearea(2);
      System.out.println(a);
      

   }
}