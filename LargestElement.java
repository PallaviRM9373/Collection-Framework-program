import java.util.ArrayList;

public class LargestElement 
{
    public static void main(String[]args)
    {
        ArrayList <Object> al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
       System.out.println(al);

       int max=(Integer)al.get(0);
       for(int i=1; i<al.size(); i++)
       {
           if(max<(Integer)al.get(i))
           {
               max=(Integer)al.get(i);
           }
       }
         System.out.println("Largest element is: "+max);
    }
}
