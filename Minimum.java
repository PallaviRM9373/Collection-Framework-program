import java.util.ArrayList;
public class Minimum
 {
    public static void main(String[]args)
    {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        System.out.println(al);

        int min=al.get(0);
        for(int num:al)
        {
        if( num<num)
        {
            min=num;
        }
        }
        System.out.println("Minimum number is: " + min);
    }
    
}
