class Thread1 extends Thread
{
    public void run()
    {
        for(int i=1;i<5;i++)
        {
            System.out.println("hi");
        }
        try{
        Thread.sleep(5000);
    }
    catch(Exception e)
    {
        e.printStackTrace();
    }
    }
    
    
}
class Thread2 implements Runnable
{
    public void run()
    {
        for(int i=1;i<5;i++)
        {
            System.out.println("hello");
        }
         try{
        Thread.sleep(5000);
    }
    catch(Exception e)
    {
        e.printStackTrace();
    }
    }
}
public class both
{
    public static void main(String[] args) {
        Thread1 t1=new Thread1();
        t1.start();
        Thread2 t2=new Thread2();
        Thread tt=new Thread(t2);
        tt.start();

    }
}