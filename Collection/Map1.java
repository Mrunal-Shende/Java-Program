import java.util.*;
class Map1
{
    public static void main(String[]args)
    {
        Map m= new HashMap();
        m.put(1,"BMW");
        m.put(2,"GTR");
        m.put(3,"Mercedes");
        m.put(4,"RR");
        m.put(5,"porsche");
        m.replace(4,"RR","lambo");

        System.out.println(m);
        System.out.println(m.size());
        System.out.println(m.get(5));
        System.out.println(m.keySet());
        System.out.println(m.entrySet());
        System.out.println(m.hashCode());
        System.out.println(m.remove(3));
        System.out.println(m.isEmpty());
        System.out.println(m.containsKey(m));
        System.out.println(m.replace(4,"RR","lambo"));
        
    }
}