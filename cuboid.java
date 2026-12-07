import java.lang.*;
import java.util.Scanner;
class cuboid{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int len,bre,hei;
        int totalArea,volume;
        System.out.println("Enter lenght breadth and height: ");
        len=s.nextInt();
        bre=s.nextInt();
        hei=s.nextInt();
        totalArea=2*(len*bre+ len*hei+hei*bre);
        volume=len*bre*hei;
        System.out.println("Total area: "+totalArea);
        System.out.println("Volume: "+volume);
    }
}