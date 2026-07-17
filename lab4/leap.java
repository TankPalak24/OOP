import java.util.Scanner;
public class leap{
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a year= ");
        int year=sc.nextInt();
        leap check=new leap();
        check.lcheck(year);

    }
    void lcheck(int year)
    {
        if(year%4==0 && year%100!=0 || year%400==0)
        {
            System.out.println("year is leapyear");
        }
        else
        {
            System.out.println("year is not leapyear");
        }
    }
}