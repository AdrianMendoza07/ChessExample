/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package core.chess.board;

import core.chess.Chess;
import java.util.ArrayList;

/**
 *
 * @author cmadrian
 */
public class Board {
    private Chess chess;
    private ArrayList<Position> positions;

    public Board() {
        this.positions = this.generatePositions();
    }

    private ArrayList<Position> generatePositions() {
        ArrayList<Position> positions = new ArrayList<>();

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                positions.add(new Position(i + 1,
                        "" + (char) (j + 97), 
                        (i + j) % 2 != 0));
            }
        }

        return positions;
    }

    public void setChess(Chess chess) {
        this.chess = chess;
    }
}
