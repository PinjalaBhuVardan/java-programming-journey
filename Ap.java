import java.util.*;
class Ap{
public static void main(String args[])
{
Scanner s=new Scanner(System.in);
System.out.println("Enter a,d,n values:");
int a,d,n;
a=s.nextInt();
d=s.nextInt();
n=s.nextInt();
int temp=a;
for(int i=0;i<n;i++)
{
System.out.print(temp+",");
temp=temp+d;
}
}
}
