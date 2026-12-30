package multithreading;

class Myth1 implements Runnable {
    Thread t1;
    Myth1()
    {
        t1=new Thread(this);
        t1.start();
    }
    public void run()
    {
        for(int i=1;i<=3;i++)
        {
            System.out.println("thread is running");
        }
        try{
            Thread.sleep(500);
        }
        catch(InterruptedException ie)
        {
            ie.printStackTrace();
        }
        
    }
    
}
public class lectureimplementpro
{
    public static void main(String[] args) {
        Myth1 m1=new Myth1();
        
    
    }
}
