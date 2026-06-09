import java.util.ArrayList;
public class CollectionDemo
 {
    public static void main(String[]args)
    {
        ArrayList <Object> al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
       System.out.println(al);
        
        ArrayList<Object> al2 = new ArrayList<>();
        al2.add(30);
        al2.add('a');
        al2.add("Pallu");
        System.out.println(al2);

        al.addAll(al2);
        System.out.println(al);

        System.out.println(al.add('b'));
        System.out.println(al);

        System.out.println(al.contains(30));
        
        System.out.println(al2.size());

        System.out.println(al.remove(1));
        System.out.println(al2.remove("Pallu"));
        System.out.println(al);
        System.out.println(al2);

        al.removeAll(al2);
        System.out.println(al);

    }
    
}
