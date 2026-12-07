import java.util.*;
class Method_Ovl
{
    void sum()
    {
        System.out.println("No parameters");

    }
    void sum(int a)
    {
        System.out.println("Single parameter:"+(a+a));

    }
    void sum(int a,int b)
    {
        System.out.println("Two same type parameters a&b:"+(a+b));
    }
    void sum(int a,char c)
    {
        System.out.println("Two different type parametersa&c: "+(a+c));
    }
}
class Method_Invoke
{
    public static void main(String args[])
    {
        int i,j;
        char k;
        Scanner s=new Scanner(System.in);
        System.out.println("Enter two integers and one character:");
        i=s.nextInt();
        j=s.nextInt();
        k=s.next().charAt(0);

        Method_Ovl obj=new Method_Ovl();
        obj.sum();
        obj.sum(i);
        obj.sum(i,j);
        obj.sum(i,k);

    }
}