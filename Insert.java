class Insert{
public static void main(String args[])
{
int a[]=new int[10];
a[0]=1;a[1]=2;a[2]=3;a[3]=4;a[4]=5;a[5]=6;
for(int i=0;i<a.length;i++)
System.out.print(a[i]+",");
System.out.println("");
int n=6;
int num=20;
int index=3;
for(int i=n;i>=index;i--)
{
a[i]=a[i-1];
}
a[index]=num;
for(int i=0;i<a.length;i++)
System.out.print(a[i]+",");
System.out.println("");
}
}
