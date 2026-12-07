import java.util.*;

class Rev_arr
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the size:");
        int S=s.nextInt();
        int n[]=new int[S];
        System.out.println("Array elements:");
        
        for(int i=0;i<S;i++)
        {
            n[i]=s.nextInt();
        }
        arr(n);
        System.out.println(Arrays.toString(n));

    }  
    static void arr(int a[]) 
    { 
        int temp;
        int start=0;
        int end=a.length-1;
        while(start<end)
        {
            temp=a[start];
            a[start]=a[end];
            a[end]=temp;
            start++;
            end--;
        }
       
    
     }
}
