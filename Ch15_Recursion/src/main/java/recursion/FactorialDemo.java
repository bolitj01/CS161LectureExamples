package recursion;

/**
   This program demonstrates the recursive
   factorial method.
*/

public class FactorialDemo
{
   public static void main(String[] args)
   {
      int n = 5;
      System.out.println(factorial(n));
   }
   
   /**
      The factorial method uses recursion to calculate
      the factorial of its argument, which is assumed
      to be a nonnegative number.
      @param n The number to use in the calculation.
      @return The factorial of n.
   */
   
   private static int factorial(int n)
   {
      if (n == 1)
         return 1;   // Base case
      else {
    	 System.out.println(n + " * ...");
         return factorial(n - 1) * n;
      }
   }
}