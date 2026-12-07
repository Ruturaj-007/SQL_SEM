class MyThread {
    synchronized void waiting() {
        try {
            System.out.println("Thread is waiting...");
            wait();

            System.out.println("Thread is resumed");
        } catch (Exception e) {
            System.out.println(e);            
        }
    }

    synchronized void notifying() {
        try {
            System.out.println("Notification sent!!");
            notify();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

public class ThreadNotify {
        public static void main(String[] args) {
        MyThread obj = new MyThread();

        Thread t1 = new Thread(() -> obj.waiting());
        Thread t2 = new Thread(() -> obj.notifying());

        t1.start();

        try {
            Thread.sleep(3000);
        } catch (Exception e) {
            System.out.println(e);
        }

        t2.start();
    }
}
