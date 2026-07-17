class Complex
{
    int real=0;
    int img=0;

    Complex(int real,int img)
    {
        this.real=real;
        this.img=img;
    }
    Complex(Complex c)
    {
        this.real=c.real;
        this.img=c.img;
    }
    Complex add(Complex c)
    {
        return new Complex(this.real+c.real,this.img+c.img);
    }
    void display()
    {
        System.out.println(real+ "+" + img+ "i");
    }
}
public class complexdisplay
{
    public static void main(String[] args) {
        Complex c1=new Complex(2, 7);
        Complex c2=new Complex(4, 6);
        Complex result=c1.add(c2);
        c1.display();
        c2.display();
        result.display();
    }
}