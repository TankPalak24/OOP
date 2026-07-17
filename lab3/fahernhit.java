import java.util.Scanner;
public class fahernhit{
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter fahernhit= ");
        int f=sc.nextInt();
        System.out.println("c= "+(((f-32))*5)/9);
    }
}