import java.util.*;
class methodOverload1{
public static void main(String args[])
{
int a[]={1,2,3,4,5};
System.out.println(reverse(10));
System.out.println(Arrays.toString(reverse(a)));
}
static int reverse(int n){
int res=0;
while(n>0)
{
int a=n%10;
res=res*10+a;
n=n/10;
}
return res;
}
static int[] reverse(int a[])
{
int b[]=new int[a.length];
for(int i=a.length-1,j=0;i>=0;i--,j++)
{
b[j]=a[i];
}
return b;
}
}
