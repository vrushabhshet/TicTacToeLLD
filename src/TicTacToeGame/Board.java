package TicTacToeGame;

import java.util.ArrayList;
import java.util.List;

import TicTacToeGame.Piece.Piece;

public class Board {
	private int size;
	private Piece[][] board;

	public Board(int size) {
		this.size = size;
		board = new Piece[size][size];
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public Piece[][] getBoard() {
		return board;
	}

	public void setBoard(Piece[][] board) {
		this.board = board;
	}

	public boolean addPiece(int row, int column, Piece piece) {

		if (board[row][column] != null) {
			return false;
		}
		board[row][column] = piece;
		return true;
	}

	boolean isBoardFull() {
		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				if (board[i][j] == null) {
					return false;
				}
			}
		}
		return true;
	}

	public void printBoard() {

		for (int i = 0; i < size; i++) {
			for (int j = 0; j < size; j++) {
				if (board[i][j] != null) {
					System.out.print(board[i][j].pieceType.name() + "   ");
				} else {
					System.out.print("    ");

				}
				System.out.print(" | ");
			}
			System.out.println();

		}
	}

}
