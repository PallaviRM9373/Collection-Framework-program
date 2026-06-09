
public class SimpleDataTypePrint
 {
    public static void main(String[]args)
    {
        Object [] o= new Object[5];
        o[0] = 10;
        o[1] = 20;
        o[2] = 'c';
        o[3] = "Hello";
        o[4] = 3.14;
        for(int i=0; i<o.length; i++)
        {
            System.out.println(o[i]);
        }

    }
    
}
