import java.util.*;
class Num_palin
{
	public static void main(String args[])
	{
		Scanner s=new Scanner(System.in);
		int b=s.nextInt();
		Check_P obj=new Check_P();
		boolean result=obj.isPalindrome(b);
		if(result)
		{
			System.out.println("palindrome");
		}
		else
		{

			System.out.println("not palindrome");
		}

		
	}
}
	class Check_P
	{


	 boolean isPalindrome(int n)
	{

		int rev=0;
		int original=n; 
		while(n>0)
		{
			int a=n%10;
			rev=rev*10+a;
			n=n/10;
		}
		
		
		return original==rev;
		
	}
}