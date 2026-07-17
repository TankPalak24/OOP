import java.util.Scanner;
class length{
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string= ");
        String str=sc.nextLine();
        int length=str.length();
        System.out.println("length= "+length);
        int i=str.length()/2;
        System.out.println(str.substring(i));
        

     }
}