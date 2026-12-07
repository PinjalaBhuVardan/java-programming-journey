import java.util.*;
class Rep_char
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter a string:");
        String str=s.nextLine();
        System.out.println("Enter two target characters:");
        char target1=s.next().charAt(0);
        char target2=s.next().charAt(0);
        int c1=0;
        int c2=0;
        for(int i=0;i<=str.length()-1;i++)
        {
            if(target1==str.charAt(i))
            {
                c1++;
            }
            if(target2==str.charAt(i))
            {
                c2++;
            }

        }
        System.out.println(c1+" "+c2);

    }
}