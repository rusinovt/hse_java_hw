import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class ParallelSum {
    private static final long N = 1_000_000_000L;

    private static long sum(long from, long to) {
        long result = 0;
        for (long i = from; i <= to; i++) {
            result += i;
        }
        return result;
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        long start = System.nanoTime();
        long single = sum(1, N);
        long singleTime = System.nanoTime() - start;

        int cores = Runtime.getRuntime().availableProcessors();
        ExecutorService pool = Executors.newFixedThreadPool(cores);
        List<Future<Long>> futures = new ArrayList<>();
        long parallel = 0;
        start = System.nanoTime();

        try {
            for (int i = 0; i < cores; i++) {
                long from = N * i / cores + 1;
                long to = N * (i + 1) / cores;
                Callable<Long> task = () -> sum(from, to);
                futures.add(pool.submit(task));
            }

            for (Future<Long> future : futures) {
                parallel += future.get();
            }
        } finally {
            pool.shutdown();
        }

        long parallelTime = System.nanoTime() - start;
        System.out.printf("Один поток: %d, %.3f мс%n", single, singleTime / 1e6);
        System.out.printf("%d потоков: %d, %.3f мс%n", cores, parallel, parallelTime / 1e6);
        System.out.printf("Отношение времени: %.2f%n", (double) singleTime / parallelTime);
    }
}
// Один поток: 208,232 мс, 20 потоков: 46,281 мс.
// Ускорение в 4,5 раза.