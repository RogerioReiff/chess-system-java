package com.tachyon.application;

import java.util.Scanner;

import com.tachyon.chess.ChessMatch;
import com.tachyon.chess.ChessPiece;
import com.tachyon.chess.ChessPosition;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		ChessMatch chessMatch = new ChessMatch();
		
		while(true) {
			UI.printBoard(chessMatch.getPieces());
			System.out.println();
			System.out.print("Source:");
			ChessPosition source = UI.readChessPosition(sc);
			
			System.out.println();
			System.out.print("Target:");
			ChessPosition target = UI.readChessPosition(sc);
			
			ChessPiece capPiece = chessMatch.performChessMove(source, target);
		}
	}

}
