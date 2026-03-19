/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package core.chess.pieces;

import core.chess.board.Position;

/**
 *
 * @author cmadrian
 */
public class Rook extends Piece {

    public Rook(boolean color){
        super(color);
        
    }

    public boolean castling(Rook rook) {
        return false;
    }

    @Override
    public boolean move(Position position) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
