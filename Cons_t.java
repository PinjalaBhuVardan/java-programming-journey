

class Exc
{
    double width,depth,height;
     Exc()
    {
        width=10;
        depth=20;
        height=30;
    }
    double volume()
    {
        return width*depth*height;
    }
}
class Cons_t
{
    public static void main(String args[])
    {
        Exc ob=new Exc();
        double vol;
        vol=ob.volume();
        System.out.println(vol);
    }
}