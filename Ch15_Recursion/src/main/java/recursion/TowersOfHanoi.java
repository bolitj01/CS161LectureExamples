package recursion;
/**
   This class demonstrates the Hanoi class, which
   displays the steps necessary to solve the Towers
   of Hanoi game.
 */

public class TowersOfHanoi
{
	//counter for steps to solve the game
	static double steps = 0;
	
	static public void main(String[] args)
	{

		for (int i = 1; i < 50; i++) {
			int numDiscs = i;

			//Recursive algorithm begins
			steps = 1;
			moveDiscs(numDiscs, 1, 3, 2);
			System.out.println("Total steps (" + i + " rings): " + steps);
		}

	}

	static void moveDiscs(int num, int fromPeg, int toPeg, int tempPeg)
	{
		if (num > 0) {
			moveDiscs(num - 1, fromPeg, tempPeg, toPeg);
			System.out.println("Move a disc from peg " + fromPeg + " to peg " + toPeg);
			steps++;
			moveDiscs(num - 1, tempPeg, toPeg, fromPeg);
		}
	}
}