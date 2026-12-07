import java.util.Scanner;
class Sum{
public static void main(String args[])
{
Scanner s=new Scanner(System.in);
System.out.println("Enter  a number:");
int n=s.nextInt();
int su=0;
for(int i=1;i<=n;i++)
{
su+=i;
}
System.out.println("sum of " +n+ " numbers is:"+su);
}
}
