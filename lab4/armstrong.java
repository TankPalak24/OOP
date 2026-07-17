 import java.util.Scanner;
 public class armstrong {
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number= ");
        int n=sc.nextInt();
        int original=n;
        int rem;
        int arm=0;
        while(n>0)
        {
rem=n%10;
arm=(rem*rem*rem)+arm;
n=n/10;
        }
if(original==arm)
{
    System.out.println("number is armstrong");
}
else
{
    System.out.println("number is not armstring");
}
    }
}
