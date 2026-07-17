package lab8;
class staticcount{
    static int count=0;
    staticcount()
    {
        count++;
        
    }
}
public class count{
    public static void main(String[] args) {
        staticcount s1=new staticcount();
        staticcount s2=new staticcount();
        staticcount s3=new staticcount();
        System.out.println("total obj are created= "+staticcount.count);
    }
}