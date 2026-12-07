import java.util.Scanner;
class Marks{
public static void main(String args[])
{
Scanner s=new Scanner(System.in);
int n,m1,m2,m3;
System.out.println("Enter marks  ");
m1=s.nextInt();
m2=s.nextInt();
m3=s.nextInt();
int total=m1+m2+m3;
float avg=total/3;
if(avg>+70)
{
System.out.println(" A ");
}
else if(avg>=60&&avg<70)
{
System.out.println("B");
}
else if(avg>=50&&avg<60)
{
System.out.println("C");
}
else if(avg>=40&&avg<50)
{
System.out.println("D");
}
else if(avg>=30&&avg<40)
{
System.out.println("E");
}
else{
System.out.println("F");
}
}
}
