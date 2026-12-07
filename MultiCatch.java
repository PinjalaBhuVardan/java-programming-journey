import java.util.*;
class MultiCatch
{
    public static void main(String []args)
    {
        try{
                int a,b;
                int c[]=new int[5];
                Scanner s=new Scanner(System.in);
                System.out.println("Enter a value:");
                a=s.nextInt();
                b=42/a;
                System.out.println(b);
                c[50]=100;
                System.out.println(c[50]);
        }
        catch(ArithmeticException e1)
        {
            System.out.println( "Divide by 0:" +e1);
        }
        catch(ArrayIndexOutOfBoundsException e2)
        {
            System.out.println(" EXception:" + e2);
        }
        System.out.println("After try/catch blocks.");
    }
}