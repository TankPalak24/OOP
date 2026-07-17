import java.util.Scanner;
public class p4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string= ");
        String s=sc.nextLine();
        for(int i=0;i<s.length();i++)
        {
            for(int j=s.length();j>i;j--)
            {
                System.out.print(" ");
            }
            for(int k=0;k<=i;k++)
            {
                System.out.print(s.charAt(k));
            }
            System.out.println(" ");
        }
    }
}
