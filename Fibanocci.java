import java.util.Scanner;
class Fibanocci
{
    public static void main(String args[])
    {
        Scanner s =new Scanner(System.in);
        System.out.println("Enter n value:");
        int n=s.nextInt();
        int i=0;
        int j=1;
        int r;
        System.out.print(i+" "+j);
        for(int a=0;a<=n;a++)
        {
            r=i+j;
            i=j;
            j=r;
            System.out.print(" "+r);
        }
    }
}
