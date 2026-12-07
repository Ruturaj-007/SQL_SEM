class Thread1 extends Thread {
    public void run() {
        while (true) {
            System.out.println("Hello World!!!");
            try {
                Thread.sleep(2000);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
class Thread2 extends Thread {
    public void run() {
        while (true) {
            System.out.println("Wear Mask for health!!");
            try {
                Thread.sleep(4000);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}
class Thread3 extends Thread {
    public void run() {
        while (true) {
            System.out.println("Use sanitizer for health Goo Corona!!");
            try {
                Thread.sleep(6000);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }
}

public class hello3seconds {
    public static void main(String[] args) {
        Thread1 t1 = new Thread1();
        Thread2 t2 = new Thread2();
        Thread3 t3 = new Thread3();

        t1.start();
        t2.start();
        t3.start();
    }
}
