
import java.util.Arrays;
import java.util.Scanner;
class sorted{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.println("Enter size of an array");
        int n=s.nextInt();
        System.out.println("Enter array elements");
        int arr[]=new int[n];

        for (int i=0;i<n;i++){
            arr[i]=s.nextInt();
        }
        int temp;
        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
          }
          
       System.out.println(Arrays.toString(arr));
    }
    }
