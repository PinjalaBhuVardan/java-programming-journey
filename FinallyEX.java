class FinallyEX
{
    static void printary()
    {
        String ary[]={"java","is","good","language"};
        try{
            for(int i=0;i<=ary.length;i++)
                System.out.println(ary[i]);
        }
        
        catch(ArrayIndexOutOfBoundsException aoe)
        {
                System.out.println("check length condition of array:"+aoe);
        }
        finally{
                System.out.println("check terminating condition");
        }

    }
    static int arth(int a,int b)
    {
        try{
                System.out.println("arth block with 2 arguments");
                return a/b;
        }
        finally{
                System.out.println("Iam try with finally and do take non zero values for b");
        }
    }
    public static void main(String args[])
    {
        printary();
        int c=arth(24,2);
        System.out.println("END OF MAIN with return value"+c);
    }
}