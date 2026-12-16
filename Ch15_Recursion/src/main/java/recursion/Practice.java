package recursion;

import java.util.ArrayList;
import java.util.Arrays;

public class Practice {

    public static void main(String[] args) {
        // System.out.println(factorial(4) + "");
        System.out.println(fib(50));
    }

    public static int fib(int n){
        if (n == 1){
            return 0;
        }
        else if (n == 2){
            return 1;
        }
        return fib(n - 1) + fib(n - 2);
    }

    public static long factorial(int n) {
        if (n == 1) {
            return 1;
        }
        if (n == 0) {
            return 1;
        }

        System.out.println("Calculating " + n + " x " + (n-1) + " factorial");
        return n * factorial(n - 1);
    }

    public static int sum(int[] nums){
        return sumHelper(nums, 0);
    }

    //i Has to be 0
    private static int sumHelper(int[] nums, int i){
        //Base case
        if (i == nums.length - 1){
            return nums[i]; //Last element
        }
        else{
            return nums[i] + sumHelper(nums, ++i);
        }
    }
}