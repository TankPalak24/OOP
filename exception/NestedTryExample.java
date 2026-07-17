public class NestedTryExample {

    public static void main(String[] args) {
        try{
            int a=20,b=0;
            int ans=a/b;
            System.out.println(ans);
        
        try{
            int arr[]={2,3,4,};
            System.out.println("array[5]= "+arr[5]);
            System.out.println("can't exist");
        }
    
        catch(ArithmeticException ae)
        {
            System.out.println("it is ArithmeticException");
        }
    }
        catch(ArrayIndexOutOfBoundsException ar){
            System.out.println("it is ArrayIndexOutOfBoundsException");
            
        }
        finally{
        System.out.println("over");
        }
    }
}
