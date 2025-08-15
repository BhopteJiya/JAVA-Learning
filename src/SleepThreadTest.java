public class SleepThreadTest {
    public static void main(String[] args) {
        System.out.println("Inside "+Thread.currentThread().getName()+"thread");
    SleepThread s=new SleepThread();
    Thread t= new Thread(s);
    t.setName("alpha");
    t.start();
        System.out.println("back in main thread");
    }
}
