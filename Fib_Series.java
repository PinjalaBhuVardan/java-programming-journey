import java.util.*;
class Fib_Series
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter a number:");
        int b=s.nextInt();
        Solution obj=new Solution();
        obj.isfib(b);
    }
}
    class Solution
    {
         void isfib(int n)
    {
        int i=0;
        int j=1;
        int sum;
        System.out.print(i+" "+j);
    
        for(int a=1;a<=n;a++)
        {
            sum=i+j;
            i=j;
            j=sum;
            System.out.print(" "+sum);
        }
    }
}
