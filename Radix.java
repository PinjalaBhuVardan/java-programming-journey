import java.lang.*;
import java.util.*;
public class Radix{
public static void main(String args[])
{
	Scanner s=new Scanner(System.in);
	s.useRadix(16);
	int x=s.nextInt();
	System.out.println(x);
}
}