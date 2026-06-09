import java.util.ArrayList;
public class ArraySize 
{
    public static void main(String[]args)
    {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        System.out.println(al);
        al.size();
        System.out.println("Size of the array is: " + al.size());
    }
    
}
