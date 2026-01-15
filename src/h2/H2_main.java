package h2;

public class H2_main {

   
    private static final long[] cache = new long[1000];

    public static void main(String[] args) {
       
        benchmark(10);
        benchmark(30);
        benchmark(40);
    }

   
    
    public static void benchmark(int n) {
        System.out.println("=== benchmark(n=" + n + ") ===");

        long t1 = System.nanoTime();
        long r1 = fibonacci(n);
        long t2 = System.nanoTime();
        System.out.println("Result (fibonacci): " + r1);
        System.out.println("Elapsed nanoseconds (fibonacci): " + (t2 - t1));
        clearCache();
        long t3 = System.nanoTime();
        long r2 = fibonacciCached(n);
        long t4 = System.nanoTime();
        System.out.println("Result (fibonacciCached): " + r2);
        System.out.println("Elapsed nanoseconds (fibonacciCached): " + (t4 - t3));
        long t5 = System.nanoTime();
        long r3 = fibonacciIterative(n);
        long t6 = System.nanoTime();
        System.out.println("Result (fibonacciIterative): " + r3);
        System.out.println("Elapsed nanoseconds (fibonacciIterative): " + (t6 - t5)); 
        System.out.println();
    }
    public static long fibonacci(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be in N (n >= 1)");
        }
        if (n == 1 || n == 2) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }
    public static long fibonacciCached(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be in N (n >= 1)");
        }
        if (n >= cache.length) {
            throw new IllegalArgumentException("n too large for cache (max " + (cache.length - 1) + ")");
        }
        if (cache[n] != 0) {
            return cache[n];
        }
        long result;
        if (n == 1 || n == 2) {
            result = 1;
        } else {
            result = fibonacciCached(n - 1) + fibonacciCached(n - 2);
        }
        cache[n] = result;
        return result;
    }
    public static long fibonacciIterative(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be in N (n >= 1)");
        }
        if (n == 1 || n == 2) {
            return 1;
        }

        long prev2 = 1;
        long prev1 = 1;
        long current = 0;

        for (int i = 3; i <= n; i++) {
            current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return current;
    }
    private static void clearCache() {
        for (int i = 0; i < cache.length; i++) {
            cache[i] = 0;
        }
    }
}
