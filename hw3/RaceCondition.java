import java.util.concurrent.atomic.AtomicInteger;

public class RaceCondition {
    private static int counter = 0;
    private static final Object lock = new Object();
    private static final AtomicInteger atomic = new AtomicInteger();

    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[4];
        long start = System.nanoTime();

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1_000_000; j++) {
                    synchronized (lock) {
                        counter++;
                    }
                }
            });
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("Synchronized: " + counter);
        System.out.printf("Time: %.3f ms%n", (System.nanoTime() - start) / 1e6);

        start = System.nanoTime();

        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1_000_000; j++) {
                    atomic.incrementAndGet();
                }
            });
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        System.out.println("AtomicInteger: " + atomic.get());
        System.out.printf("Time: %.3f ms%n", (System.nanoTime() - start) / 1e6);
    }
}
// synchronized: 156,910 мс, AtomicInteger: 34,900 мс.
// AtomicInteger оказался быстрее в 4,5 раза.