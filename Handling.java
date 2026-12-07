class Handling
{
    public static void main(String args[])
    {
        int a,b,c;
        boolean z;
        String str;
        try
        {
            a=Integer.parseInt(args[0]);
            b=Integer.parseInt(args[1]);
            System.out.println("division:"+(a/b));
            z=Boolean.parseBoolean(args[2]);
            if(!z)
            {
                str=null;
            }
            else
            {
                str="welcome to srgec";
            }
            c=Integer.parseInt(args[3]);
            System.out.println("substring:"+str.substring(c));
        }
        catch(ArithmeticException e)
        {
            System.out.println("Divison error due to denominator have zero"+e);
        }
        catch(ArrayIndexOutOfBoundsException e1)
        {
            System.out.println("Few command lines arguments are passed,array boundary error"+e1);
        }
        catch(NumberFormatException e2)
        {
            System.out.println("Must enter integer values ,given number format is wrong"+e2);
        }
        catch(StringIndexOutOfBoundsException e3)
        {
            System.out.println("Substring is not possible with given index"+e3);
        }
        catch(NullPointerException e4)
        {
            System.out.println("String not intializing it contains null"+e4);
        }
    }
}