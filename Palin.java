import java.util.Scanner;
class Palin{
public static void main(String args[])
{
Scanner s=new Scanner(System.in);
System.out.println("Enter a number:");
int n=s.nextInt();
int a=n;
int res=0;
while(a>0)
{
int b=a%10;
res=res*10+b;
a=a/10;
}System.out.println(res);
if(res==n){
System.out.println("Given number is a palindrome");
}
else{
System.out.println("Given number is not  a palindrome");
}
}
}
