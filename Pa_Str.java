import java.util.*;
class Pa_Str
{
    
        Scanner s=new Scanner(System.in);
        String str1=s.next();
        String str2="";
    boolean isPalin(String a)
    {
        for(int i=a.length()-1;i>=0;i--)
        {
            str2+=a.charAt(i);
        }
        if(str2.equals(a))
        {
            System.out.println("Palindrome");
            return true;
        }
        else
        {
            System.out.println("Not palindrome");
            return false;
        }
    }
    public static void main(String atgs[])
    {
        Pa_Str obj=new Pa_Str();
        obj.isPalin(obj.str1);
    }
    
}
