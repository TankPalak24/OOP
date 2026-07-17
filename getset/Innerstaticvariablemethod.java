class staticvariablemethod {
    String name;
    int rollno;
    static int totaladdmission=0;


    staticvariablemethod(String name,int rollno)
    {
        this.name=name;
        this.rollno=rollno;
        totaladdmission++;
    }
    static void getter()
    {
        System.out.println("total= "+totaladdmission);
    }
}
public class Innerstaticvariablemethod {
public static void main(String[] args) {
    staticvariablemethod s1=new staticvariablemethod("palak", 232);
        staticvariablemethod s2=new staticvariablemethod("krishna", 189);
        staticvariablemethod.getter();
        

}
    
}
