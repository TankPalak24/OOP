import java.util.Scanner;
public class palindrom
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter n= ");
        int n=sc.nextInt();
        int rem;
        int rev=0;
        int original=n;

        while (n!=0) {
            rem=n%10;
            rev=rev*10+rem;
            n=n/10;

            
        }
    
    if(original==rev)
    {
        System.out.println("palindrom");
    }
    else
    {
        System.out.println("not palindrom");
    }
}
}