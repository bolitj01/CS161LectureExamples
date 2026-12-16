package recursion;
import java.util.Scanner;

/**
   This program demonstrates the recursive
   binary search method.
*/

public class RecursiveBinarySearch
{
   public static void main(String [] args)
   {
      int searchValue;  // The value to search for
      int result;       // The search result
      String input;     // A line of input
      char again;       // To hold a single character

      // The values in the following array are sorted
      // in ascending order.
      int numbers[] = {101, 142, 147, 189, 199, 207, 222,
                       234, 289, 296, 310, 319, 388, 394,
                       417, 429, 447, 521, 536, 600};

      // Create a Scanner object for keyboard input.
      Scanner keyboard = new Scanner(System.in);

      do
      {
         // Get a value to search for.
         System.out.print("Enter a value to " +
                          "search for: ");
         searchValue = keyboard.nextInt();

         // Search for the value
         result = binarySearch(numbers, 0,
                               (numbers.length - 1),
                               searchValue);

         // Display the results.
         if (result == -1)
         {
            System.out.println(searchValue +
                               " was not found.");
         }
         else
         {
            System.out.println(searchValue +
                               " was found at " +
                               "element " + result);
         }

         // Does the user want to search again?
         System.out.print("Do you want to search again? " +
                          "(Y or N): ");
         // Consume the remaining newline.
         keyboard.nextLine();
         // Read a line of input.
         input = keyboard.nextLine();

      } while (input.charAt(0) == 'y' ||
               input.charAt(0) == 'Y');
   }

   /**
      Recursive binary search method.
      
      @param array The sorted array to search
      @param first The starting index
      @param last The ending index
      @param value The value to search for
      @return The index of the value if found, or -1 if not found
   */
   public static int binarySearch(int[] array, int first, int last, int value)
   {
      // Base case: search space is exhausted
      if (first > last)
         return -1;

      // Calculate the middle index
      int middle = (first + last) / 2;

      // Check if the middle element matches the search value
      if (array[middle] == value)
         return middle;

      // If the value is less than the middle element,
      // search the left half recursively
      else if (value < array[middle])
         return binarySearch(array, first, middle - 1, value);

      // Otherwise, search the right half recursively
      else
         return binarySearch(array, middle + 1, last, value);
   }

}