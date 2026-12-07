class Exaj extends Thread
{
    public void run()
    {
        try{
        for(int i=1;i<=5;i++)
        {
            System.out.println(Thread.currentThread().getName()+":"+i);
            Thread.sleep(500);

        }
    }
    catch(InterruptedException e)
    {
        System.out.println(e);
    }

    }
}
class Alive
{
    public static void main(String args[])
    {
        try{
            Exaj t1=new Exaj();
            Exaj t2=new Exaj();
            t1.setName("A");
            t2.setName("B");
            t1.start();
            t2.start();
            System.out.println("is"+t1.getName()+"alive?"+t1.isAlive());
            System.out.println("is"+t2.getName()+"alive?"+t2.isAlive());
            t1.join();
            System.out.println("is"+t1.getName()+"alive?"+t1.isAlive());
            t2.join();
            System.out.println("is"+t2.getName()+"alive?"+t2.isAlive());
        }
        catch(InterruptedException e)
        {
            System.out.println(e);
        }
        System.out.println("Both threads have completed execution");
    }
}