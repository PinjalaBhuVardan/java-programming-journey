import java.util.*;
interface GEC_CSE
{
    final int Ccode=48;
    final String Bcode="05";
}
  interface Reg_Lat
{
    final int reg=1;
    final int lateral=5;
}
interface RollNo
{
    final int year=23;
    void printRollNo();
}
class CSE_RNO implements GEC_CSE,Reg_Lat,RollNo
{
    public void printRollNo(){
        String sno;
        int admission;
        Scanner s=new Scanner(System.in);
        System.out.println("Enter admission(1/5):");
        admission=s.nextInt();
        System.out.println("Enetr your 2 character ROLLNO:");
        sno=s.next();
        if(reg==admission)
        System.out.println("ROLLNO of student in CSE is:"+year+Ccode+reg+"A"+Bcode+sno);
        else
        System.out.println("ROLLNO of student inCSE is:"+24+Ccode+lateral+"A"+Bcode+sno);
    }

    }
    class Multiple_Inheritance_RollNo

    {
        public static void main(String args[])
        {
            CSE_RNO ob1=new CSE_RNO();
            ob1.printRollNo();
        }
    }

