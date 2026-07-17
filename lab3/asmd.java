import java.util.Scanner;
public class asmd {
    public static void main(String arr[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a= ");
        int a=sc.nextInt();
        System.out.println("enter b= ");
        int b=sc.nextInt();
        
        System.out.println("1 - +");
        System.out.println("2 - -");
        System.out.println("3 - *");
        System.out.println("4 - /");

System.out.println("enter choice= ");
char ch=sc.next().charAt(0);

switch(ch)
{
    case '+':
        System.out.println("Addition= "+(a+b));
        break;


         case '-':
            System.out.println("Subtraction= "+(a-b));
            break;

            case '*':
                System.out.println("Multiplication= "+(a*b));
                break;

                case '/':
                    System.out.println("Division= "+(a/b));
                    break;
}





    }
}
