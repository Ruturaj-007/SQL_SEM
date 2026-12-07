class PrimeThread extends Thread {
    public void run() {
        for(int n = 2; n<=50; n++) {
            boolean flag = true;

            for(int i = 2; i < n; i++) {
                if (n % i == 0) {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                System.out.println("Prime No: " + n);
            }
        }
    }
}
class VowelThread extends Thread {
    public void run() {
       String str = "MATHEMATICS";
       int count = 0;

       for (int i = 0; i < str.length(); i++) {
        char ch = str.charAt(i);

            if (ch == 'A' || ch == 'E' ||
                ch == 'I' || ch == 'O' || ch == 'U') {
                count++;
            }
       }

       System.out.println("Vowels count : " + count);
    }
}




public class vowelPrime {
       public static void main(String[] args) {
        System.out.println("hello");

        VowelThread v1 = new VowelThread();
        PrimeThread p1 = new PrimeThread();

        v1.start();
        p1.start();
    }
}
