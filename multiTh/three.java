class NumberThread extends Thread {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i);
        }
    }
}

class SquareThread extends Thread {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Square: " + (i * i));
        }
    }
}

class CubeThread extends Thread {
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Cube: " + (i * i * i));
        }
    }
}

public class three {
    public static void main(String[] args) throws InterruptedException {
        NumberThread t1 = new NumberThread();
        SquareThread t2 = new SquareThread();
        CubeThread t3 = new CubeThread();

        t1.setPriority(3);
        t2.setPriority(5);
        t3.setPriority(7);

        t1.start();
        t2.start();
        t3.start();

        t1.join();
        t2.join();
        t3.join();
    }
}