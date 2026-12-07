import java.util.Scanner;
public class All{
public static void main(String args[])
{
Scanner s=new Scanner(System.in);
System.out.println("Enter size of an array");
int n=s.nextInt();
int A[]=new int[n];
System.out.println("Enter array elements:");
for(int i=0;i<n;i++)
{
A[i]=s.nextInt();
}
Sum(A);
Second(A);	
System.out.println("Enter a key value");
int key=s.nextInt();
Search(key,A);
}
static void Sum(int a[]){
int sum=0;
for(int i=0;i<a.length;i++)
{
sum=sum+a[i];
}
System.out.println("Sum is:"+sum);
}
static void Search(int b,int a[]){
for(int i=0;i<a.length;i++)
{
if(a[i]==b){
System.out.println("Element found index is:"+i);
System.exit(0);
}
}
System.out.println("Not found");
}
static void Second(int d[]){
int m1=d[0];
int m2=d[0];
for(int i=0;i<d.length;i++)
{
if(d[i]>m1)
{
m2=m1;
m1=d[i];
}
else if(d[i]>m2)
{
m2=d[i];
}
}
System.out.println("Second maximum:"+m2);
}
}
