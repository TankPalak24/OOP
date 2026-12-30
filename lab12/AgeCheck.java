// Custom Exception Class
class AgeException extends Exception
{
    AgeException(String message)
    {
        super(message);
    }
}

// Main Class
public class AgeCheck
{
    public static void main(String[] args)
    {
        try
        {
            // Get age from command line argument
            int age = Integer.parseInt(args[0]);

            // Check age condition
            if(age < 18)
            {
                throw new AgeException("Age is less than 18. You are not eligible.");
            }
            else
            {
                System.out.println("You are eligible.");
            }
        }
        catch(AgeException e)
        {
            System.out.println("Exception: " + e.getMessage());
        }
        catch(NumberFormatException e)
        {
            System.out.println("Invalid input. Please enter a valid number.");
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Please provide age as command line argument.");
        }
    }
}