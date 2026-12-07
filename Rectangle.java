import java.util.*;
class Rectangle
{
    static void perimeter(int a,int b)
    {
        int peri=2*(a+b);
        System.out.println("perimeter of rectangle:"+peri);
    }
    static void area(int a,int b)
    {
        
        int area=a*b;
        System.out.println("area of rectangle:"+area);
    }
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        System.out.println("enter two values for perimeter:");
        int l,b;
        l=s.nextInt();
        b=s.nextInt();
        perimeter(l,b);
        System.out.println("enter two values for area:");
        int len,bre;
        len=s.nextInt();
        bre=s.nextInt();
        area(len,bre);
    }
}