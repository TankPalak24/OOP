import java.util.Scanner;
public class oddeven{
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number= ");
        int n=sc.nextInt();
        oddeven check=new oddeven();
        check.oecheck(n);
    }
    void oecheck(int n)
    {
        if(n%2==0)
        {
            System.out.println("number is even");
        }
        else
        {
            System.out.println("number is odd");
        }
    }

}