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
public class Pawn extends Piece {

    public Pawn(boolean color){
        super(color);
        
    }

    public boolean promote(int type) {
        return true;
    }



    @Override
    public boolean move(Position position) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    
}
