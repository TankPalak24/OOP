class staticdemo {
    int accno;
    double balance;
    static String bankname;

    staticdemo(int accno,double balance)
    {
        this.accno=accno;
        this.balance=balance;
    }
    int ngetter()
    {
        return accno;
    }
    double bgetter()
    {
        return balance;
    }
    
}
public class Innerstaticvariable {
public static void main(String[] args) {

    staticdemo s1=new staticdemo(1111, 1000);

    //for static name initialized--------------
    staticdemo.bankname="BANK OF BARODA";

    System.out.println(" accno= "+s1.ngetter()+"\n"+"balance= "+s1.bgetter());
    System.out.println(" bankname= "+s1.bankname);
    staticdemo s2=new staticdemo(2222, 2000);
    staticdemo.bankname="BANK OF BARODA";
    System.out.println(" accno= "+s2.ngetter()+"\n"+"balance= "+s2.bgetter());
    System.out.println(" bankname= "+s1.bankname);



}
    
}
