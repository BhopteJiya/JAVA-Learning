public class ThreadTest {
    public static void main(String[] args) {
        System.out.println("inside main thread");
        Thread1 m =new Thread1();
        Thread t= new Thread(m);
        t.start();
        System.out.println("back in main class");
    }
}
