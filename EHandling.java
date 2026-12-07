class EHandling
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
            System.out.println("Divison is:"+a/b);
            z=Boolean.parseBoolean(args[2]);
            if(!z)
                str=null;
            else
                str="Welcome to SRGEC";
            c=Integer.parseInt(args[3]);
            System.out.println("substring is:"+str.substring(c));
        }
        catch(ArithmeticException e)
        {
            System.out.println("Divide error,due to denominator 0"+e);
        }
        catch(ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Few command line argument are passed,Array boundary error"+e);
        }
        catch(NumberFormatException e)
        {
            System.out.println("Must enter Integer numbers,given number format is wrong:"+e);
        }
        catch(StringIndexOutOfBoundsException e)
        {
            System.out.println("Susbstring is not possible with given index:"+e);
        }
        catch(NullPointerException e)
        {
            System.out.println("String not intialized,it contains null:"+e);
        }
    }
    
}