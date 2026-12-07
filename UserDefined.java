import java.util.*;
class WrongBranchCodeException extends Exception{
    WrongBranchCodeException(String s1)
    {
        super(s1);
    }
}
class WrongBranchNameException extends Exception{
    WrongBranchNameException(String s2)
    {
        super(s2);
    }
}
class WrongRollNumberException extends Exception{
    WrongRollNumberException(String s3){
        super(s3);
    }
}
class UserDefinedException
{
    public static void main(String args[])
    {
        try{
            int b;
            Scanner s=new Scanner(System.in);
            System.out.println("Enter Branch code:");
            b=s.nextInt();
            if(b!=5)
            {
                throw new WrongBranchCodeException("you are not belonging to CSE-C");

            }
            String branch;
            System.out.print("Enter Branch Name:");
            branch=s.next();
            if(branch.compareTo("CSE-C")!=0)
            {
                throw new WrongBranchNameException("You are entered wrong branch name");
            }
            String CSERNO="481A05,485A05";
            String rno;
            System.out.print("Enter Roll Number:");
            rno=s.next();
            if(rno.length()!=10||CSERNO.indexOf(rno.substring(2,8))==-1)
            {
                throw new WrongRollNumberException("You are entered wrong roll number");
            }

        }
        catch(WrongBranchCodeException e)
        {
            System.out.println(e);
        }
        catch(WrongBranchNameException e)
        {
            System.out.println(e);
        }
        catch(WrongRollNumberException e)
        {
            System.out.println(e);
        }
    }
}