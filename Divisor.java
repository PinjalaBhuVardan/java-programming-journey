import java.util.*;
interface A
{
    void sum(int n);
}
class B implements A
{
    public void sum(int n)
    {
        int sum=0;
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                sum+=i;
            }
        }
        System.out.println(sum);

    }
}
class Divisor
{
    public static void main(String args[])
    {
        
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        B obj=new B();
        obj.sum(n);
    }
}
