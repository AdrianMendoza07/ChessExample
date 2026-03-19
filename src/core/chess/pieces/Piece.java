/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package core.chess.pieces;

import java.util.ArrayList;

import core.chess.Chess;
import core.chess.board.Position;

/**
 *
 * @author cmadrian
 */
public abstract class Piece {

    protected boolean color;
    protected Chess chess;
    protected Position position;

    public Piece(boolean color){

        this.color = color;
    }
    
    public static ArrayList<Piece> generatePieces(){
        ArrayList<Piece> pieces = new ArrayList<>();

        for (int i = 0; i < 2; i++) {
            pieces.add(new King(i == 0));
            pieces.add(new Queen(i == 0));
            for (int j = 0; j < 2; j++) {
                pieces.add(new Bishop(i==0));
                pieces.add(new Rook(i==0));
            }
            for (int j2 = 0; j2 < 9; j2++) {
                pieces.add(new Pawn(i==0));
            }
            
        }

        return pieces;
    }

    public void setChess(Chess chess) {
        this.chess = chess;
    }

    public abstract boolean move(Position position);

}
