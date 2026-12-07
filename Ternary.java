import java.util.*;
class Ternary
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter a value:");
        int a=s.nextInt();
        System.out.println("Enter b value:");
        int b=s.nextInt();
        System.out.println("Enter c value:");
        int c=s.nextInt();
        int res;
        res=(a>b?(a>c?a:c):(b>c?b:c));
        char max=(res==a?('a'):(res==b?'b':'c'));
        System.out.println("max:"+max);
    }
}