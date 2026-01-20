import java.util.LinkedList;
class linklist
{
    public static void main(String[]args)
    {
        LinkedList r= new LinkedList();
        r.add("jorden");
        r.add("adidas");
        r.add("Nike");   //dublicate can stored by linklist
        r.add("Nike");
        System.out.println(r);

        r.addFirst("popular");
        r.addLast("Shoes");
        System.out.println(r);

        System.out.println(r.removeFirst());
        System.out.println(r.getFirst());

        System.out.println(r.removeLast());
        System.out.println(r.getLast());


    }
}