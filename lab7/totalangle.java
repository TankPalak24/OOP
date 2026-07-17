
import java.util.Scanner;
class angle {
    int hour;
    int minute;

    void setter(int h, int m) {
        hour = h;
        minute = m;
    }

    double hoursideangle() {
        return (hour+minute/60)*30;
    }

    double minutesideangle() {
        return minute*6;
    }

    void totalangle() {
        double hangle=hoursideangle();
        double mangle=minutesideangle();
        double t=Math.abs(hangle-mangle);

        
    }
}
public class totalangle
{
    public static void main(String[] args) {
        angle a1=new angle();
        a1.setter(9, 0);
        a1.hoursideangle();
        a1.minutesideangle();
        a1.totalangle();
    }
}