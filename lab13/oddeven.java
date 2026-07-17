package lab13;
class even extends Thread
{
   public void run()
    {
        for(int i=1;i<=20;i++)
        {
            if(i%2==0)
            {
                System.out.println(i);
            }
        }
        try{
            Thread.sleep(1000);
        }
        catch(Exception e1)
        {
            e1.printStackTrace();
        }
    }
}
class odd extends Thread
{
    public void run()
    {
        for(int i=1;i<=20;i++)
        {
            if(i%2!=0)
            {
                System.out.println(i);
            }
        }
        try{
            Thread.sleep(3000);
        }
        catch(Exception e1)
        {
            e1.printStackTrace();
        }
    }
}

public class oddeven 
{
    public static void main(String[] args) {
        even e1=new even();
        e1.start();
        odd o1=new odd();
        o1.start();
    }
}