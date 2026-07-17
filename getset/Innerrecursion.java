import java.util.Scanner;
class recursion {
    int findfact(int n)
    {
        if(n==1)
        {
            return 1;
        }
        else
        {
            return n*findfact(n-1);
        }
    }
}
public class Innerrecursion {
public static void main(String[] args) {
   Scanner sc=new Scanner(System.in); 
   System.out.println("enter the n= ");
   int n=sc.nextInt();
   recursion factorial=new recursion();
   int ans=factorial.findfact(n);
   System.out.println("ans= "+ans);
}
    
}
