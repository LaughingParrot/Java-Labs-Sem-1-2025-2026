public class YieldDemo {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("T1 running");
                Thread.yield(); // give chance to others
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("T2 running");
                Thread.yield();
            }
        });

        t1.start();
        t2.start();
    }
}
