import java.util.Scanner;

public class DivideNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            String n1 = sc.next();
            int num1 = Integer.parseInt(n1);

            System.out.print("Enter second number: ");
            String n2 = sc.next();
            int num2 = Integer.parseInt(n2);

            int result = num1 / num2;
            System.out.println("Result = " + result);
        }
        catch (NumberFormatException e) {
            System.out.println("Error: Input must be an integer.");
        }
        catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        }

        sc.close();
    }
}