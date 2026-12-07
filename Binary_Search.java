import java.util.*;
class Binary_Search
{
    public static void main(String[] args)
    {
        int first,last,mid,n,key,flag=0;
      
        Scanner s=new Scanner(System.in);
        System.out.println("Enter array size:");
        n=s.nextInt();
        int a[]=new int[n];
       
        System.out.println("Enter array elements:");
        for(int i=0;i<n;i++)
        {
            a[i]=s.nextInt();
        }
        System.out.println("Enter key value:");
        key=s.nextInt();
        first=0;
        last=(a.length-1);


        while(first<=last)
        {
            mid=(first+last)/2;
            if(a[mid]==key){
            System.out.println(key+"Element found at index "+mid);
            flag=1;
            return;
        }
        else if(a[mid]<key)
        {
            first=mid+1;
            
        }
        else 
        {
            last=mid-1;
        }

    } 
    if(flag==0)
    {
        System.out.println("Element not found in given array");
    } 
        

    }
}