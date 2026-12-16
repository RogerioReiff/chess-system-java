package com.tachyon.chess.pieces;

import com.tachyon.board.Board;
import com.tachyon.board.Position;
import com.tachyon.chess.ChessPiece;
import com.tachyon.chess.Color;

public class Pawn extends ChessPiece {

	public Pawn(Board board, Color color) {
		super(board, color);
	}

	@Override
	public String toString() {
		return "P";
	}

	@Override
	public boolean[][] possibleMoves() {
		boolean[][] mat = new boolean[getBoard().getRows()][getBoard().getColumns()];

		Position pos = new Position(0, 0);
		
		if(getColor() == Color.WHITE) {
			pos.setValues(position.getRow() -1, position.getColumn());
			if(getBoard().positionExists(pos) && !getBoard().thereIsAPiece(pos)) {
				mat[pos.getRow()][pos.getColumn()] = true;
			}
			
			pos.setValues(position.getRow() -2, position.getColumn());
			Position p2 = new Position(position.getRow() -1, position.getColumn());
			if(getBoard().positionExists(pos) && !getBoard().thereIsAPiece(pos) && getBoard().positionExists(p2) && !getBoard().thereIsAPiece(p2) && getMoveCount() == 0) {
				mat[pos.getRow()][pos.getColumn()] = true;
			}
			
			pos.setValues(position.getRow() -1, position.getColumn() -1);
			if(getBoard().positionExists(pos) && isThereOpponentPiece(pos)) {
				mat[pos.getRow()][pos.getColumn()] = true;
			}
			
			pos.setValues(position.getRow() -1, position.getColumn() +1);
			if(getBoard().positionExists(pos) && isThereOpponentPiece(pos)) {
				mat[pos.getRow()][pos.getColumn()] = true;
			}
		}
		else {
			pos.setValues(position.getRow() +1, position.getColumn());
			if(getBoard().positionExists(pos) && !getBoard().thereIsAPiece(pos)) {
				mat[pos.getRow()][pos.getColumn()] = true;
			}
			
			pos.setValues(position.getRow() +2, position.getColumn());
			Position p2 = new Position(position.getRow() +1, position.getColumn());
			if(getBoard().positionExists(pos) && !getBoard().thereIsAPiece(pos) && getBoard().positionExists(p2) && !getBoard().thereIsAPiece(p2) && getMoveCount() == 0) {
				mat[pos.getRow()][pos.getColumn()] = true;
			}
			
			pos.setValues(position.getRow() +1, position.getColumn() -1);
			if(getBoard().positionExists(pos) && isThereOpponentPiece(pos)) {
				mat[pos.getRow()][pos.getColumn()] = true;
			}
			
			pos.setValues(position.getRow() +1, position.getColumn() +1);
			if(getBoard().positionExists(pos) && isThereOpponentPiece(pos)) {
				mat[pos.getRow()][pos.getColumn()] = true;
			}
		}
		
		return mat;
	}

}
