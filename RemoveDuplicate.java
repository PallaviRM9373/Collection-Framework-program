import java.util.*;
public class RemoveDuplicate 
{
    public static void main(String[]args)
    {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(13);
        al.add(20);
        al.add(10);
        System.out.println(al);

        ArrayList <Integer> remove=new ArrayList<>();

        for(int num:al)
        {
            if(!remove.contains(num))
            {
                remove.add(num);
            }
        }
        System.out.println("After removing duplicate elements: "+remove);
    }
}

