 class cube {
    String name;
    double height;
    double width;
    double depth;

    void setter(String n,double h,double w,double d)
    {
        name=n;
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
    cube c1 = new cube();
    cube c2=new cube();

    System.out.println("volumes= ");

    c1.setter("CUBE1",10,10,10);
    c2.setter("CUBE2",20,20,20);

    System.out.println(" "+c1.getter());
        System.out.println(" "+c2.getter());

    
    
}
    
}
