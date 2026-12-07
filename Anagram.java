import java.util.*;
class Anagram
{
    public static void main(String args[])
    {
        Scanner s =new Scanner(System.in);
        System.out.println("Enter two strings:");
        String str1=s.next();
        String str2=s.next();
        String str3=str1.toUpperCase();
        String str4=str2.toUpperCase();
        if(str3.length()!=str4.length())
        {
            System.out.println("Not a anagram");
        }
        char []c1=str3.toCharArray();
        char []c2=str4.toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);
    
       if( isAnagram(c1,c2))
       {
        System.out.println(" anagram");
       }
       else{
        System.out.println("Not a anagram");
       }
    }

    static boolean isAnagram(char[] a,char[] b)
    {
        for(int i=0;i<a.length;i++)
        {
            if(a[i]!=b[i]){
            return false;
        }
       }
            
        return true;
            
        
    }

}