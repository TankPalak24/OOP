public class multicatch {

    public static void main(String[] args) {
        int a = 5, b = 0;
        int arr[] = { 1, 2, 3 };

        try {
            int ans = a / b;
            System.out.println(ans);
            System.out.println(arr[5]);

        } catch (ArithmeticException ae) {
            System.out.println("can't divide" + "\n" + ae.toString());
        } catch (ArrayIndexOutOfBoundsException ae) {
            System.out.println("Generalized form" + "\n" + ae.toString());

        } finally {
            System.out.println("over");
        }
    }
}