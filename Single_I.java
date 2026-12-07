class P
{
    double r=10d;
    double pi=3.14d;
    void perimeter()
    {
        double peri=2*pi*r;
        System.out.println(peri);
    }

}
class Q extends P
{
    //int a=10;
   // int b=10;
    void area()
    {
        double c=pi*r*r;
        System.out.println(c);
    }

}
class Single_I
{
    public static void main(String args[])
    {
        Q q=new Q();
        q.perimeter();
        q.area();
    }
}
