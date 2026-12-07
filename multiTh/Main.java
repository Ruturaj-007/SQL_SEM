class MyThread extends Thread {
    boolean suspended = false;

    synchronized void customSuspend() {
        suspended = true;
    }

    synchronized void customResume() {
        suspended = false;
        notify();
    }

    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {

                synchronized (this) {
                    while (suspended) {
                        wait();
                    }
                }

                System.out.println(i);
                Thread.sleep(500);
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        MyThread t = new MyThread();

        t.start();

        try {
            Thread.sleep(2000);

            t.customSuspend();
            System.out.println("Thread Suspended");

            Thread.sleep(5000);

            t.customResume();
            System.out.println("Thread Resumed");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}