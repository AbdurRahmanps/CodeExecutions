package ThreadSafe;

public class WithoutThreadSafe {
    public static void main(String[] args) throws InterruptedException {
        StringBuilder sb = new StringBuilder();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                sb.append(i); // No synchronization
            }
        };

        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        // Expected length = 5780, but likely less due to race condition
        System.out.println("Length (not thread-safe): " + sb.length());
    }
}
/*        | i       | Number of characters |
        | ------- | -------------------- |
        | 0–9     | 1                    |
        | 10–99   | 2                    |
        | 100–999 | 3                    |

0–9 → 10 numbers → 10 × 1 = 10
10–99 → 90 numbers → 90 × 2 = 180
100–999 → 900 numbers → 900 × 3 = 2700

Total per thread: 10 + 180 + 2700 = 2890 characters
With two threads, theoretically the maximum length = 2890 × 2 = 5780 (ignoring race conditions)

 */
