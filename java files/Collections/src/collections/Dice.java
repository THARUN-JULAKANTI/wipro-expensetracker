package collections;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
public class Dice {
    // private HashSet to store unique dice values
    private Set<Integer> diceValues;

    // Constructor initializing the HashSet
    public Dice() {
        diceValues = new HashSet<>();
    }

    // Method to add dice value
    public void recordDiceValue(int value) {
        diceValues.add(value);
    }

    // Method to return unique dice values
    public Set<Integer> getUniqueDiceValues() {
        return diceValues;
    }
}
