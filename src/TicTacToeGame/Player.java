package TicTacToeGame;

import TicTacToeGame.Piece.Piece;

public class Player {
	private String id;
	private Piece piece;
	
	public Player(String id, Piece piece) {
		this.id = id;
		this.piece = piece;
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public Piece getPiece() {
		return piece;
	}
	public void setPiece(Piece piece) {
		this.piece = piece;
	}
}
