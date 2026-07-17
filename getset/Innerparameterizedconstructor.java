class parameterizedconstructor {
    int rollno;
    String name;
    String uniname;

    parameterizedconstructor(int rn, String n)
    {
        rollno=rn;
        name=n;

    }
    void getter()
    {
        System.out.println(" "+rollno +"\n" +name +"\n");
    }

}
public class Innerparameterizedconstructor {

    public static void main(String[] args)
     {
                
        

        parameterizedconstructor p1=new parameterizedconstructor(232, "Palak");


        parameterizedconstructor p2=new parameterizedconstructor(189, "Krishna");
                
        System.out.println("welcome to Darshan University");
        p1.getter();
                
        System.out.println("welcome to Darshan University");
        p2.getter();
    }
}
