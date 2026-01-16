package h2;

public class H2_main {
    public static void main(String[] args) {
        int n = 35; 
        benchmark(n);
    }

    public static long fibonacci(int n) {
        if (n <= 1) {
            return n;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    private static final int MAX = 1000;
    private static long[] cache = new long[MAX];

    public static long fibonacciCached(int n) {
        if (n <= 1) {
            return n;
        }

        if (cache[n] != 0) {
            return cache[n];
        }

        cache[n] = fibonacciCached(n - 1) + fibonacciCached(n - 2);

        return cache[n];
    }

    public static long fibonacciIterativ(int n) {
        if (n <= 1) {
            return n;
        }

        long previous = 0; 
        long current = 1;  
        long result = 0;

        for (int i = 2; i <= n; i++) {
            result = previous + current; 
            previous = current;          
            current = result;            
        }

        return result;
    }

    public static void benchmark(int n) {
        long startTime, endTime, result;

        startTime = System.nanoTime();
        result = fibonacci(n);
        endTime = System.nanoTime();
        System.out.println("Fibonacci of " + n + " is: " + result);
        System.out.println("elapsed nanoseconds (fibonacci): " + (endTime - startTime));

        startTime = System.nanoTime();
        result = fibonacciCached(n);
        endTime = System.nanoTime();
        System.out.println("Fibonacci of " + n + " is: " + result);
        System.out.println("elapsed nanoseconds (fibonacciCached): " + (endTime - startTime));

        startTime = System.nanoTime();
        result = fibonacciIterativ(n);
        endTime = System.nanoTime();
        System.out.println("Fibonacci of " + n + " is: " + result);
        System.out.println("elapsed nanoseconds (fibonacciIterativ): " + (endTime - startTime));
    }
}