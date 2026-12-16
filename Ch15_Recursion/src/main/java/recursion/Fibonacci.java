package recursion;
/**
   This program demonstrates the recursive fib method.
*/

public class Fibonacci
{

    static int totalCount = 0;


    public static void main(String[] args) {
        for (int i = 3; i < 50; i++) {
            long startTime = System.nanoTime();
            System.out.println(fibonacci(i));
            long endTime = System.nanoTime();
            long totalTime = endTime - startTime;
            System.out.printf("i: %d, time: %d\n", i, totalTime / 1000);
        }
        System.out.println("Total: " + totalCount);
    }

    public static long fibonacci(long n) {
        if (n == 1) {
            totalCount++;
            return 0;
        } else if (n == 2) {
            totalCount++;
            return 1;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }
}
