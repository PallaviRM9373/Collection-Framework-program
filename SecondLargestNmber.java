import java.util.ArrayList;
public class SecondLargestNmber 
{
    public static void main(String[]args)
    {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(10);
        al.add(20); 
        al.add(30);
        al.add(40);
        System.out.println(al);

        int max=Integer.MIN_VALUE;
        int secMax=Integer.MIN_VALUE;

        for(int num:al)
        {
            {
                if(num>max)
                {
                  secMax=max;
                  max=num;
                }
                else if(num>secMax && num!=max)
                {
                    secMax=num;
                }
            }
        }
        System.out.println("Second largest number is: " + secMax);
    }
    
}
