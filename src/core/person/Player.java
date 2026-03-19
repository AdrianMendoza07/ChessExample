/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package core.person;

import core.chess.Chess;
import core.chess.board.Position;
import core.chess.pieces.Piece;

/**
 *
 * @author cmadrian
 */
public class Player {

    private int id;
    private String name;
    private Chess chess;

    public Player(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setChess(Chess chess) {
        this.chess = chess;
    }

    public boolean movePiece(Piece piece, Position position) {
        return true;
    }


}
