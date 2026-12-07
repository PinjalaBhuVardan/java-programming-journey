import java.util.Scanner;
class Digit{
public static void main(String atgs[])
{
Scanner s=new Scanner(System.in);
System.out.println("Enter a number:");
int n=s.nextInt();
int c=0;
while(n!=0)
{
int r=n%10;
n=n/10;
System.out.println(r);
c++;
}
System.out.println("Number of digits:"+c);
}
}