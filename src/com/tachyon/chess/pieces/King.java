package com.tachyon.chess.pieces;

import com.tachyon.board.Board;
import com.tachyon.chess.ChessPiece;
import com.tachyon.chess.Color;

public class King extends ChessPiece {

	public King(Board board, Color color) {
		super(board, color);
	}

	@Override
	public String toString() {
		return "K";
	}
}
