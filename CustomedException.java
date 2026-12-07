import java.util.*;

class InvalidAgeException extends Exception
{
      public InvalidAgeException(String str)
    {
        super(str);
    }
    public class CustomException
    {
        public static void Validate(int age) throws InvalidAgeException
        {
            if(age<18)
            {
                throw new InvalidAgeException("Not eligible to vote");
            }
            else
            {
                System.out.println("eligible to vote");

          }
        }
        public static void main(String args[])
        {
            try{
            int a;
            Scanner s=new Scanner(System.in);
            System.out.println("Enter a value:");
            a=s.nextInt();
            Validate(a);
        }
        catch(InvalidAgeException e)
        {
            System.out.println(e);
        }
        }
        
    }
}