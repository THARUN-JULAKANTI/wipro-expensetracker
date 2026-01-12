package collections;
import java.util.Scanner;
import java.util.HashSet;
public class EmmaHashSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Scanner scanner = new Scanner(System.in);
	        Dice diceGame = new Dice();

	        System.out.print("Enter number of dice rolls: ");
	        int rolls = scanner.nextInt();

	        for (int i = 1; i <= rolls; i++) {
	            System.out.print("Enter value for roll " + i + " (1-6): ");
	            int value = scanner.nextInt();

	            if (value >= 1 && value <= 6) {
	                diceGame.recordDiceValue(value);
	            } else {
	                System.out.println("Invalid dice value! Enter between 1 and 6.");
	                i--; // allow retry for invalid input
	            }
	        }

	        System.out.println("\nUnique Dice Values Rolled:");
	        for (int val : diceGame.getUniqueDiceValues()) {
	            System.out.println(val);
	        }

	        scanner.close();
	}

}
