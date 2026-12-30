package multithreading;
class Mth1 implements Runnable {
    public void run()
    {
        for(int i=1;i<=4;i++)
        {
            System.out.println("running");
        }
    }
}

public class threadimplement
{
        public static void main(String[] args) {
            
            //for implementing--
            //1 obj creat-reference-- class
            //2 thread creat
            //3 start method call
            
        Mth1 obj=new Mth1();
        Thread t1=new Thread(obj);
        t1.start();
        
        
    }
}
