 import java.util.Scanner;
 class constructor {
    int rollno;
    constructor()
    {
    
    
    }

}
public class Innerconstructor {

    public static void main(String[] args)
     {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a rollno= ");
        int r=sc.nextInt();
        System.out.println("rollno = "+r);
        constructor c1=new constructor();
    }
}
