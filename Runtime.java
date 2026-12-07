class Shape
{
    double dim1;
    double dim2;
    void area()
    {
        System.out.println("area to be calculated");
    }
}
class Triangle extends Shape
{
    Triangle(double a,double b)
    {
        dim1=a;
        dim2=b;
    }
    void area()
    {

        System.out.println("area:"+(0.5*dim1*dim2));
    }
}
class Rectangle extends Shape{

    Rectangle(double a,double b)
    {
        dim1 =a;
        dim2= b;
    }
    void area()
    {
        System.out.println("area:"+(dim1*dim2));
    }
}
class Runtime
{
    public static void main(String args[])
    {
        Shape s=new Shape();
        s.area();

        Triangle t=new Triangle(10,20);
        Rectangle r=new Rectangle(5,6);
        Shape rp;
        rp=t;
        rp.area();
        rp=r;
        rp.area();
    }
}