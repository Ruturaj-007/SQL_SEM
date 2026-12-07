class SharedResource {
    int data;
    boolean available = false;

    synchronized void produce(int value) {
        try {
            while (available) {
                wait();
            }

            data = value;
            System.out.println("Produced: " + value);

            available = true;
            notify();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    synchronized void consume(int value) {
        try {
            while (!available) {
                wait();
            }

            System.out.println("Consumed: " + data);

            available = false;
            notify();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

public class producerConsumer {
    public static void main(String[] args) {
        SharedResource sh_obj = new SharedResource();

        Thread Producer = new Thread(() -> sh_obj.produce(100));
        Thread Consumer = new Thread(() -> sh_obj.consume(0));

        Producer.start();
        Consumer.start();
    }
}


/*
        . Algorithm / Pseudocode
1. Create a shared resource class.
2. Initialize data and available = false.
3. Create a synchronized produce() method.
4. If data is already available, producer waits.
5. Producer stores data and calls notify().
6. Create a synchronized consume() method.
7. If data is unavailable, consumer waits.
8. Consumer reads data and calls notify().
9. Create Producer and Consumer threads.
10. Start both threads.
*/