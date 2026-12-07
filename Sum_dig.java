class Sum_dig
{
    public static void main(String args[])
    {
        int dig=123;
        int sum=0;
        while(0<dig)
        {
            int n=dig%10;
            sum+=n;
            dig=dig/10;


        }
        System.out.println("sum of digits:"+sum);
    }
}