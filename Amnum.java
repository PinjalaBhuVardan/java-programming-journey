import java.util.Scanner;
import java.lang.*;
class Amnum{
public static void main(String args[])
{
Scanner s=new Scanner(System.in);
System.out.println("Enter a number:");
int n=s.nextInt();
int res=0;
int a=n;
while(a>0){
int r=a%10;
res=res+r*r*r;
a=a/10;
}
System.out.println(res);
if(res==n){
System.out.println("Given number is armstrong number");
}
else{
System.out.println("Given number is not a armstrong number");
}
}
}
