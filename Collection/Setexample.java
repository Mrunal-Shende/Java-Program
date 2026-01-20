
import java.util.*;
public class Setexample
 {
    
    public static void main(String[]args)
    {
        //Creating an object of set class declearing object of interger type
        HashSet a=new HashSet();
        //Adding all element to list
        a.addAll(Arrays.asList(new Integer[] {1,3,2,4,8,9,0}));
        //Again declaring object of set class //with reference to HashSet
        HashSet b= new HashSet();
        b.addAll(Arrays.asList(new Integer[]{1,3,2,7,5,6,4,0,7,5}));
        Set union =new HashSet(a); //To find union
        union.addAll(b);
        System.out.println("Union of the two Set");
        System.out.println(union);

        HashSet intersection = new HashSet(a);
        intersection.retainAll(b);
        System.out.println("Intersection of the two set");
        System.out.println(intersection);

        //to find the Symetric difference
        HashSet difference = new HashSet(a);
        difference.removeAll(b);
        System.out.println("Difference of the two set");
        System.out.println(difference);

        System.out.println(b.clone());
    }
}
