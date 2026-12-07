class RotateLeft{
public static void main(String args[])
{
int a[]={1,2,3,4,5};
for(int x:a)
System.out.print(x+",");
System.out.println("");
int temp=a[a.length-1];
for(int i=a.length-1;i>=1;i--)
{
a[i]=a[i-1];
}
a[0]=temp;
for(int x:a)
System.out.print(x+",");
System.out.print("");
}
}