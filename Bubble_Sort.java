 import java.util.*;
 class Bubble_Sort
 {
    public static void main(String args[])
    {
      int n,t;
      Scanner s=new Scanner(System.in);
      System.out.println("Enter array size:");
      n=s.nextInt();
      int []a=new int[n];
      System.out.println("Enter array elments:");
      for(int i=0;i<n;i++)
      {
         a[i]=s.nextInt();
      }
      for(int i=0;i<n;i++)
      {
        for(int j=0;j<n-i-1;j++)
        {
          if(a[j]>a[j+1])
          {
            t=a[j];
            a[j]=a[j+1];
            a[j+1]=t;
          }
        }
      }
      System.out.println("after sorted the elements are:");
      for(int i=0;i<n;i++)
      {
        System.out.print("  " +a[i]);
      }

    }
 }