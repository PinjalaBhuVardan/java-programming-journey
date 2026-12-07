class Vow_Con
{
    public static void main(String args[])
    {
        String str="Bhu";
        int vow=0;
        int con=0;
        char n[]={'a','e','i','o','u','A','E','I','O','U'};
        for(int i=0;i<=str.length()-1;i++)
        {
            for(int j=0;j<=n.length-1;j++)
            {
            if(str.charAt(i)==(n[j]))
            {
                vow++;
            }
            }
            
                con++;
        }
             System.out.println("vowels:"+vow);
            System.out.println("constants:"+con);
        }
}
