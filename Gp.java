import java.util.*;
class Gp{
public static void main(String args[])
{
Scanner s=new Scanner(System.in);
System.out.println("Enter a,r,n values:");
int a,r,n;
a=s.nextInt();
r=s.nextInt();
n=s.nextInt();
int temp=a;
for(int i=0;i<n;i++)
{
System.out.print(temp+",");
temp=temp*r;
}
}
}