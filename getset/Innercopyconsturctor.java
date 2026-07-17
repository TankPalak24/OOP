class copyconsturctor {
    int rollno;
    String name;
    int age;

    copyconsturctor(int rollno,String name,int age)
    {
        this.rollno=rollno;
        this.name=name;
        this.age=age;
    }
    copyconsturctor(copyconsturctor s)
    {
        this.rollno=s.rollno;
        this.name=s.name;
        this.age=s.age;
    }
    int rgetter()
    {
        return rollno;
    }
    String ngetter()
    {
        return name;
    }
    int agetter()
    {
        return age;
    }

    }
    public class Innercopyconsturctor {
    
        public static void main(String[] args) {
            copyconsturctor c1=new copyconsturctor(232,"palak",18);
            copyconsturctor c2=new copyconsturctor(189,"krishna",18);
            System.out.println("rollno=  "+c1.rgetter()+"\n"+ "name= "+c1.ngetter()+"\n"+"age= "+c1.agetter());
            System.out.println("rollno=  "+c2.rgetter()+"\n"+ "name= "+c2.ngetter()+"\n"+"age= "+c2.agetter());

        }
    }

