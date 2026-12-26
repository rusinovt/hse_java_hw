public class FirstThreads {
    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[10];

        for (int i = 0; i < threads.length; i++) {
            int id = i + 1;
            threads[i] = new Thread(() -> {
                for (int step = 1; step <= 5; step++) {
                    System.out.println("Поток " + id + ", шаг " + step);
                }
            });
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }
    }
}

// За три запуска порядок вывода ни разу не совпал.