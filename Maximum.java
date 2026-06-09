import java.util.ArrayList;
public class Maximum 
{
    public static void main(String[]args)
    {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(10);
        al.add(20); 
        al.add(30);
        al.add(40);
        System.out.println(al);

        int max=al.get(0);
        for(int num:al)
        {
            if(num>max)
            {
                max=num;
            }
        }
        System.out.println("Maximum number is: " + max);
    }
    
}
