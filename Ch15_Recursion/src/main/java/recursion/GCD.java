package recursion;

import java.util.Scanner;

/**
 * This program demonstrates the recursive gcd method.
 */

public class GCD {

    static int total_divisions = 0;

    public static void main(String[] args) {
        //x must be > y
        long x = 1548008755920L;
        long y = 956722026041L;

        // Display the GCD.
        System.out.println("The greatest common divisor " +
                "of these two numbers is " +
                gcd(x, y));
        System.out.println(total_divisions);
    }

    /**
     * The gcd method calculates the greatest common
     * divisor of the arguments passed into x and y.
     *
     * @param x A number.
     * @param y Another number.
     * @returns The greatest common divisor of x and y.
     */

    public static long gcd(long x, long y) {
        x = Math.abs(x);
        y = Math.abs(y);
        if (x < y) {
            throw new IllegalArgumentException("Must have x > y");
        }
        if (x % y == 0)
            return y;
        else {
            System.out.printf("%d %% %d = %d\n", x, y, x % y);
            total_divisions++;
            return gcd(y, x % y);
        }

    }
}