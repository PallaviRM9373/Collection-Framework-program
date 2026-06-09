import java.util.ArrayList;

public class EvenOdd 
{
    public static void main(String[]args)
    {
     ArrayList<Integer> al=new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(13);
        al.add(24);
        al.add(35);
        System.out.println(al);

        ArrayList<Integer> even=new ArrayList<>();
        ArrayList<Integer> odd=new ArrayList<>();

        for(int i=0;i<al.size();i++)
        {
            if(al.get(i)%2==0)
            {
                even.add(al.get(i));
            }
            else
            {
                odd.add(al.get(i));
            }
        }
        System.out.println("Even numbers are: "+even);
        System.out.println("Odd numbers are: "+odd);
    }
}
