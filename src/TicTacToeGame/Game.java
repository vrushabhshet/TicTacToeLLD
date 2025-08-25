package TicTacToeGame;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Scanner;

import TicTacToeGame.Piece.Piece;
import TicTacToeGame.Piece.PieceType;

public class Game {
	Deque<Player> players;
	Board gameBoard;

	public Game() {
		initializeGame();
	}

	private void initializeGame() {
		players = new LinkedList<>();
		Player player1 = new Player("Player 1", new Piece(PieceType.X));
		Player player2 = new Player("Player 2", new Piece(PieceType.O));
		players.add(player1);
		players.add(player2);
		gameBoard = new Board(3);
	}

	public String startGame() {
		boolean result = false;
		Scanner scanner = new Scanner(System.in);
		try {
			while (!result) {
				Player currentPlayer = players.removeFirst();

				gameBoard.printBoard();
				if (gameBoard.isBoardFull()) {
					System.out.println("The game is a draw!");
					result = true;
					break;
				}

				System.out.print("Player:" + currentPlayer.getId() + " Enter row,column: ");

				String input = scanner.nextLine();
				String[] inputs = input.split(",");
				if (inputs.length != 2) {
					System.out.println("Invalid input format. Please enter row,column.");
					players.addFirst(currentPlayer);
					continue;
				}
				int inputRow, inputColumn;
				try {
					inputRow = Integer.parseInt(inputs[0].trim());
					inputColumn = Integer.parseInt(inputs[1].trim());
				} catch (NumberFormatException e) {
					System.out.println("Invalid numbers. Please enter valid row and column.");
					players.addFirst(currentPlayer);
					continue;
				}

				if (inputRow < 0 || inputRow >= gameBoard.getSize() || inputColumn < 0 || inputColumn >= gameBoard.getSize()) {
					System.out.println("Row and column must be between 0 and " + (gameBoard.getSize() - 1) + ".");
					players.addFirst(currentPlayer);
					continue;
				}

				boolean pieceAddedSuccessfully = gameBoard.addPiece(inputRow, inputColumn, currentPlayer.getPiece());
				if (!pieceAddedSuccessfully) {
					System.out.println("Incorrect position chosen, try again");
					players.addFirst(currentPlayer);
					continue;
				}
				players.addLast(currentPlayer);

				boolean winner = isThereWinner(inputRow, inputColumn, currentPlayer.getPiece().pieceType);
				if (winner) {
					gameBoard.printBoard();
					System.out.println(currentPlayer.getId() + " wins!");
					return currentPlayer.getId();
				}

			}
		} finally {
			scanner.close();
		}
		return "tie";

	}

	private boolean isThereWinner(int row, int col, PieceType pieceType) {
	    boolean rowMatch = true, colMatch = true, diagMatch = true, antiDiagMatch = true;
	    int n = gameBoard.getSize();

	    for (int i = 0; i < n; i++) {
	        if (gameBoard.getBoard()[row][i] == null || gameBoard.getBoard()[row][i].pieceType != pieceType) rowMatch = false;
	        if (gameBoard.getBoard()[i][col] == null || gameBoard.getBoard()[i][col].pieceType != pieceType) colMatch = false;
	        if (gameBoard.getBoard()[i][i] == null || gameBoard.getBoard()[i][i].pieceType != pieceType) diagMatch = false;
	        if (gameBoard.getBoard()[i][n - 1 - i] == null || gameBoard.getBoard()[i][n - 1 - i].pieceType != pieceType) antiDiagMatch = false;
	    }

	    return rowMatch || colMatch || diagMatch || antiDiagMatch;
	}


}