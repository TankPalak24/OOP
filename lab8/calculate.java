package lab8;

class House
{
    private String address;
    private int numofrooms;
    private double area;

    House(String a,int n,double ar)
    {
        address=a;
        numofrooms=n;
        area=ar;
    }
    String agetter()
    {
        return address;
    }
    int ngetter()
    {
        return numofrooms;
    }
    double argetter()
    {
        return area;
    }
    double pricecount(double price)
    {
       return price*area;
    }
}
public class calculate
{
    public static void main(String[] args) {
        House h1=new House("abcd", 4, 200);
        House h2=new House("pqrst", 5, 450);
       
       System.out.println(""+h1.agetter()+h1.ngetter()+h1.argetter()+h1.pricecount(20));
    System.out.println(""+h2.agetter()+h2.ngetter()+h2.argetter()+h2.pricecount(40));

    }
}