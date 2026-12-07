class SizeArr{
public static void main(String args[])
{
int a[]={1,2,3,4,5};
System.out.println(a.length);
int b[]=new int[2*a.length];
for(int i=0;i<a.length;i++)
{
b[i]=a[i];
}
a=b;
System.out.println(a.length);
for(int x:a)
System.out.print(x+",");
}
}

