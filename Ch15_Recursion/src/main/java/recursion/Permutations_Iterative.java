package recursion;
import java.util.ArrayList;
import java.util.Arrays;

public class Permutations_Iterative {

	public static void main(String[] args) {
		
		String word = "PROG";
        char[] characters = word.toCharArray();
        Arrays.sort(characters);
        String sortedString = new String(characters);
		
        do {
            System.out.println(sortedString);
            sortedString = permute(sortedString);
        } while (!sortedString.equals(new String(characters)));
	}
	
	private static String permute(String str) {
        char[] characters = str.toCharArray();
        int n = characters.length;
        int k = -1;

        // Step 1: Find the largest index k such that characters[k] < characters[k + 1]
        for (int i = n - 2; i >= 0; i--) {
            if (characters[i] < characters[i + 1]) {
                k = i;
                break;
            }
        }

        // If no such index exists, the permutation is the last permutation
        if (k == -1) {
            reverse(characters, 0, n - 1);
            return new String(characters);
        }

        // Step 2: Find the largest index l greater than k such that characters[k] < characters[l]
        int l = n - 1;
        for (int i = n - 1; i > k; i--) {
            if (characters[k] < characters[i]) {
                l = i;
                break;
            }
        }

        // Step 3: Swap characters[k] and characters[l]
        swap(characters, k, l);

        // Step 4: Reverse the sequence from characters[k + 1] up to the end
        reverse(characters, k + 1, n - 1);

        return new String(characters);
    }

    private static void reverse(char[] array, int start, int end) {
        while (start < end) {
            swap(array, start, end);
            start++;
            end--;
        }
    }

    private static void swap(char[] array, int i, int j) {
        char temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
	
}
