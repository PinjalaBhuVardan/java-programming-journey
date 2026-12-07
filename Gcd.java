import java.util.*;
class Gcd
{
     public static void main(String args[])
    {
    Scanner s=new Scanner(System.in);

    System.out.println("Enter two values:");
    int a=s.nextInt();
    int b=s.nextInt();
    check obj=new check();
    int result= obj.gcd(a,b);
    System.out.println(result);


    }
  } 
  class check
  {

  
  int gcd(int n1,int n2)
    {
        if(n2==0)
        {
            return n1;
        }
        else
        {
            return gcd(n2,n1%n2);
        }
    }

  }

