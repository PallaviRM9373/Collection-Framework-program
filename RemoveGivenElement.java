import java.util.ArrayList;
public class RemoveGivenElement
 {
    public static void main(String[]args)
    {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(10);
        al.add(20); 
        al.add(30);
        al.add(40);
        System.out.println(al);

        int remove=20;
        for(int num:al)
        {
            if(num==remove)
                {
                  al.remove(Integer.valueOf(num));
                }
            else
                {

                  System.out.println(num);
               }
            
        }
    }
    
}
