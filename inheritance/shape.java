class Shape {
    String colour;
    String name;
    Shape(String colour,String name)
    {
        this.colour=colour;
        this.name=name;

    }
}
class Circle extends Shape
{
    
   Circle(String colour,String name)
   {
    super(colour, name);
   }
   void area(double r)
   {
    System.out.println("r= "+r);
    System.out.println("a= "+(r*r*3.14));
   }
    
}
class Rectriangle extends Shape
{
    Rectriangle(String colour,String name)
    {
        super(colour, name);
    }
    void area(double h,double w)

    {
        System.out.println("h= "+h);
        System.out.println("w= "+w);
        System.out.println("h,w= "+(h*w));
    }
}
class Triangle extends Shape
{
    Triangle(String colour,String name)
    {
        super(colour, name);
    }
    void area(double l,double w)
    {
        System.out.println("l= "+l);
        System.out.println("w= "+w);
        System.out.println("a= "+(0.5*l*w));
    }
}
public class shape {
public static void main(String[] args) {
    
    Circle c=new Circle("black", "circle");
    Rectriangle r=new Rectriangle("blue", "rectriangle");
    Triangle t=new Triangle("red", "triangle");
    c.area(2);
    r.area(10, 10);
    t.area(10, 10);
}
    
}