package Usecaseclass;

public class GameTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  Game player1 = new Game();
	        Game player2 = new Game(80, "Sword");
	        System.out.println("Game Weapon: " + player2.weapon);
	        System.out.println("Game Weapon: " + player1.weapon);

	}

}
