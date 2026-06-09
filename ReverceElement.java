import java.util.ArrayList;
public class ReverceElement
 {
     public static void main(String[]args)
    {
        ArrayList<Integer> al=new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(13);
        System.out.println(al);

        ArrayList<Integer> reverse=new ArrayList<>();

    for(int i=al.size()-1; i>=0; i--)
    {
        reverse.add(al.get(i));
    }
    System.out.println("After reversing elements: "+reverse);
  }
}

