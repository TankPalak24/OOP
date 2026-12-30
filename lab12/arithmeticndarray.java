public class arithmeticndarray
{
    public static void main(String[] args) {
        try{
            int a=10;
            int b=0;
            int ans=a/b;
            System.out.println(ans);
            int arr[]=new int[5];
            System.out.println(arr[9]);

        }
        catch(ArithmeticException ae)
        {
            ae.printStackTrace();
        }
        catch(ArrayIndexOutOfBoundsException arr)
        {
            arr.printStackTrace();

        }
    }
    
}