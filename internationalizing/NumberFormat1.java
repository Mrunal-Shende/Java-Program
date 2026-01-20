import java.text.*;
import java.util.*;
class NumberFormat1
{
    public static void main(String[]args)
    {
        double d= 1234.5678;
        NumberFormat N
        = NumberFormat.getInstance(Locale.ITALY);
        NumberFormat nf1
        = NumberFormat.getInstance(Locale.US);
        NumberFormat nf2
        = NumberFormat.getInstance(Locale.JAPAN);
        NumberFormat nf3
        = NumberFormat.getInstance(Locale.UK);

        System.out.println("ITALY representation of" + d+":"+N.format(d));
        System.out.println("US representation of" + d+":"+nf1.format(d));
        System.out.println("JAPAN representation of" + d+":"+nf2.format(d));
        System.out.println("UK representation of" + d+":"+nf3.format(d));
        
    }
}