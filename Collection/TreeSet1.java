import java.util.*;
class TreeSet1
{
    public static void main(String[]args)
    {
        TreeSet<Integer> Set =new TreeSet<Integer>();
        Set.add(11);
        Set.add(12);
        Set.add(99);
        Set.add(77);
        System.out.println("Lowestvalue:" +Set.pollFirst());
        System.out.println("Highestvalue:"+Set.pollLast());

        System.out.println(Set.last());
        System.out.println(Set.clone());
        System.out.println(Set.first());
        System.out.println(Set.isEmpty());
        System.out.println(Set.size());
    }
}