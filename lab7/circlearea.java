package lab7;
class circle
{
    double radius;
    double PI=3.14;
      

    void setter(double r)
    {
        radius=r;

    }
    double area()
   {
    return radius*radius*PI;
   }
}
public class circlearea
{
    public static void main(String[] args) {
        circle c1=new circle();
        c1.setter(20);
        System.out.println("area= "+c1.area());
    }
}