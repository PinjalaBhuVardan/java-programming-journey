import java.lang.*;
import java.util.Scanner;
class area{
    public  static void main(String args[]){
        float base,height,area;
        System.out.println("Enter two values: ");
        Scanner s=new Scanner(System.in);
        base=s.nextFloat();
        height=s.nextFloat();
        area=base*height/2;
        System.out.println("Area of the triangle :"+area);
    }
}