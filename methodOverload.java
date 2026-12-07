import java.lang.*;
import java.util.*;
class methodOverload{
public static void main(String args[])
{
Scanner s=new Scanner(System.in);
System.out.println("Enter l,b and r values:");
double l=s.nextDouble();
double b=s.nextDouble();
double r=s.nextDouble();

System.out.println(area(l,b));
System.out.println(area(r));
}
static double area(double l,double b)
{
double area=l*b;
return area;
}
static double area(double r)		
{
return Math.PI*r*r;
}
}