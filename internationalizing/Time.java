import java.text.DateFormat;
import java.util.*;
public class Time
{
    static void printTime(Locale locale)
    {
        DateFormat formatter=DateFormat.getTimeInstance(DateFormat.DEFAULT,locale);
        Date currentDate=new Date();
        String time=formatter.format(currentDate);
        System.out.println(time+"in locale"+locale);
    }
    public static void main(String[]args)
    {
        printTime(Locale.JAPAN);
        printTime(Locale.UK);
        printTime(Locale.FRANCE);
        printTime(Locale.CANADA);
        printTime(Locale.ITALY);
        printTime(Locale.KOREA);
        printTime(Locale.CHINA);
    }
}