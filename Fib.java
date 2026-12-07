import java.util.*;
class Fib
{
public static void main(String args[])
{
System.out.println("Enter a number:");
Scanner s=new Scanner(System.in);
int n=s.nextInt();
int a,b,c;
a=0;
b=1;
System.out.print(a+","+b+",");
for(int i=0;i<n-2;i++)
{
c=a+b;
a=b;
b=c;
System.out.print(c+",");
}
}
}
