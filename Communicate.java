class Producer extends Thread
{
    StringBuffer sb=new StringBuffer();
    public void run()
    {
        synchronized(sb){
        for(int i=1;i<=10;i++)
        {
            sb.append(i+":");
            System.out.println("appending");
            try{
                Thread.sleep(100);
            }
            
            catch(InterruptedException ie){
                System.out.println(ie);
        }
        sb.notify();

        }
        
    }

    }
}
class Consumer extends Thread{
    Producer prod;
    Consumer(Producer prod){
        this.prod=prod;
    }
    public void run(){
        synchronized(prod.sb){
            try{
                prod.sb.wait();
            }
            catch(Exception e)
            {
                System.out.println(e);

            }
            System.out.println("data is :"+prod.sb);
        }
    }
}
class Communicate
{
    public static void main(String args[])
    {
        Producer p=new Producer();
        Consumer c=new Consumer(p);
        Thread t1=new Thread(p);
        Thread t2=new Thread(c);
        t2.start();
        t1.start();
    }
}