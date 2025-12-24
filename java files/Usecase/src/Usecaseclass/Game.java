package Usecaseclass;

public class Game {
	int health;
    String weapon;

    // Default Constructor
    Game() {
        health = 100;
        weapon = "None";
    }

    // Parameterized Constructor
    Game(int health, String weapon) {
        this.health = health;
        this.weapon = weapon;
    }
}
