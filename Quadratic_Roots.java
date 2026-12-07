import static java.lang.Math.*;
import java.util.*;
class Quadratic_Roots
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter a value:");
        int a=s.nextInt();
        System.out.println("Enter b value:");
        int b=s.nextInt();
        System.out.println("Enter c value:");
        int c=s.nextInt();
        float r1,r2,real,img;
        double D;
        if(a==0)
        {
            System.out.println("Invalid Equation ");
            return;
        }
        D=b*b-4*a*c;
        double sqrtD=sqrt(abs(D));
        if(D>0)
        {
            System.out.println("Roots are real and Different");
            r1=(float)(-b+sqrtD)/(2*a);
            r2=(float)(-b-sqrtD)/(2*a);
            System.out.format("root1=%.2f and root2=%.2f",r1,r2);

        }
        else if(D==0)
        {
            System.out.println("Roots are real and same");
            r1=r2=-(float)(b/(2*a));
            System.out.format("root1=%.2f and root2=%.2f",r1,r2);
        }
        else
        {
            System.out.println("Roots are complex and different");
            real=(float)(b/(2*a));
            img=(float)(sqrtD/(2*a));
            System.out.format("root1=%.2f+i%.2f and root2=%.2f-i%.2f",real,img,real,img);
        }

    }
}