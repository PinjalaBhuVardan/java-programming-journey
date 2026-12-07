import java.util.*;
class Rev_Str
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter  String value:");
        String str1=s.nextLine();
        Palindrome(str1);
    
    }
    static void Palindrome(String str)
    {

         String str2="";
        for(int i=str.length()-1;i>=0;i--)
        {
            str2+=str.charAt(i);
        }
        System.out.println (str2);
        if(str.equals(str2))
        {
            System.out.println("Palindrome");
        
        }
        else{
            System.out.println("Not a palindrome");
        }

    }
    
 }
