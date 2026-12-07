import java.util.*;
class Max_min
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter the size:");
        int n=s.nextInt();
        int a[]=new int[n];
        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();

        }
        bubbleSort(a);
        System.out.println(Arrays.toString(a));
        System.out.println("Maximum element:"+a[a.length-1]);
        System.out.println("Minimum element:"+a[0]);
    }
        static void  bubbleSort(int b[])
        {
            int temp;
            for(int i=0;i<b.length-1;i++)
            {
                for(int j=0;j<b.length-1-i;j++)
                {
                    if(b[j]>b[j+1])
                    {
                        temp=b[j+1];
                        b[j+1]=b[j];
                        b[j]=temp;
                    }
                }
            }
        }
    }
