import java.util.ArrayList;

public class SmallestElement 
{
    public static void main(String[]args)
    {
        ArrayList <Object> al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
       System.out.println(al);

       int min=(Integer)al.get(0);
       for(int i=1; i<al.size(); i++)
       {
           if(min>(Integer)al.get(i))
           {
               min=(Integer)al.get(i);
           }
       }
         System.out.println("Smallest element is: "+min);
    }
    
}
