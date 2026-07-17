public class trycatch {

    public static void main(String[] args) {
        int a = 10, b = 0;
        System.out.println("before stet");
        try {
            int ans = a / b;

            System.out.println(ans);

        } catch (Exception ae) {
            System.out.println("can't divide");

        }
        try {
            int c = 4, d = 0;
            int ans = a / b;
            System.out.println(ans);

        } catch (Exception ve) {
            System.out.println("it's also can't divide" + ve.toString());
        }

    }
}