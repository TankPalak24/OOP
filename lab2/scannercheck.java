import java.util.Scanner;

    public class scannercheck
    {
public static void main(String arr[])
{
    
    Scanner sc=new Scanner(System.in);
    System.out.println("enter character= ");
    char ch=sc.next().charAt(0);
    if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u' && ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
    {
        System.out.println("vowel");
    }
    else
    {
        System.out.println("consonent");
    }

}
    }
    

    
