class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Thread running via Runnable interface");
    }
}
public class MyRunnable2 {
    public static void main(String[] args) {
        Thread t1 = new Thread(new MyRunnable());
        t1.start();
    }
}
