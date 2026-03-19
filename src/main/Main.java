/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.util.ArrayList;

import core.chess.Chess;
import core.chess.board.Board;
import core.chess.pieces.Piece;
import core.person.Player;

/**
 *
 * @author cmadrian
 */
public class Main {
    
    public static void main(String[] args) {
        Player player1 = new Player(101,"Juancho");
        Player player2 = new Player(102, "Marioncho");

        Board board = new Board();

        ArrayList<Piece> pieces = Piece.generatePieces();

        Chess chess = new Chess(player1, player2, pieces, board);
    
    }
    
}
