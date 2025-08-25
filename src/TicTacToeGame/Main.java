package TicTacToeGame;

public class Main {
	public static void main (String[] args) {
        Game game = new Game();
        String result = game.startGame();
        if(result == "tie") {
			System.out.println("game result is: tie");
			return;
		}
        System.out.println("game winner is: " + result);

	}

}
