public class ThreadTest {
    private static final Object lock = new Object();
    private static boolean printA = true;

    public static void main(String[] args) {
        Thread tA = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                synchronized (lock) {
                    while (!printA) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print("A");
                    printA = false;
                    lock.notifyAll();
                }
            }
        });

        Thread tB = new Thread(() -> {
            for (int i = 0; i < 100; i++) {
                synchronized (lock) {
                    while (printA) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print("B");
                    printA = true;
                    lock.notifyAll();
                }
            }
        });

        tA.start();
        tB.start();
    }
}