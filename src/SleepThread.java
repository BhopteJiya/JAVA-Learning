public class SleepThread implements Runnable {
    public void run()
    {
        for(int i=1;i<=10;i++) {
            try{
                Thread.sleep(1000);
            }
            catch(InterruptedException ie){
                System.out.println(ie);
            }
            System.out.println("Inside "+Thread.currentThread().getName()+i+"times");
        }
    }

}
