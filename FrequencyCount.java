import java.util.ArrayList;
public class FrequencyCount 
{
    public static void main(String[]args)
    {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(10);
        al.add(20); 
        al.add(30);
        al.add(40);
        al.add(10);
        al.add(20);
        System.out.println(al);

        for(int i=0;i<al.size();i++)
        {
           int count=1;
              for(int j=i+1;j<al.size();j++)
              {
                if(al.get(i)==al.get(j))
                {
                     count++;
                }
              } 
               System.out.println( al.get(i)+"-----------> " + count);
        }
       
    }
    
}
