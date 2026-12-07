import java.util.*;
class Method_Block
{
    int r;
    float peri,area;
    final float PI=3.14f;
    float Perimeter()
    {
        peri=2*PI*r;
        return peri;
    }
    void Calculate_area()
    {
        area=PI*r*r;
        System.out.println("area is:"+area);
    }
}
class Method_Acess
{
    public static void main(String[] args)
    {
        Scanner s=new Scanner(System.in);
        Method_Block mb=new Method_Block();
        System.out.println("Give the radius:");
        mb.r=s.nextInt();
        mb.peri=mb.Perimeter();
        System.out.println("perimeter :"+mb.peri);
        mb.Calculate_area();

    }
}