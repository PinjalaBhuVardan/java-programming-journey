import java.util.*;
interface CSE
{
    final int ccode=48;
    final String bcode="05";
}
interface reg_lat
{
    
    final int reg=1;
    final int lat=5;
}
interface rol
{
    final int year=23;
    void printroll();
}

class CSE_ROLL implements CSE,reg_lat,rol{
    public void printroll()
    {
        int adm;
        String sno;
        Scanner s=new Scanner(System.in);
        System.out.println("Enter admission number(1/5):" );
        adm=s.nextInt();
        System.out.println("Enter two character serial number:");
        sno=s.next();
        if(reg==adm)
        {
            System.out.println("Roll number of cse  student is:"+year+ccode+reg+"A"+bcode+sno);
        }
        else
        {
            System.out.println("Roll number of cse student is:"+24+ccode+lat+"A"+bcode+sno);
        }
    }
}
class Roll_NUM
{
    public static void main(String args[])
    {
        CSE_ROLL ob=new CSE_ROLL();
        ob.printroll();
    }
}