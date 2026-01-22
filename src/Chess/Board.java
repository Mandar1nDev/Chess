package Chess;

import Chess.Piece.Figure;
import Chess.Piece.Pawn;

import java.util.HashMap;

public class Board {
    public HashMap<Coordinates, Figure> board = new HashMap<>();

    public void setFigure(Coordinates coordinates, Figure figure){
        figure.coordinates = coordinates;
        board.put(coordinates, figure);
    }
    public void setDefaultPosition(){
        for (Row row: Row.values()){
            setFigure(new Coordinates(row, 2), new Pawn(Color.WHITE, new Coordinates(row, 2)));
            setFigure(new Coordinates(row, 7), new Pawn(Color.BLACK, new Coordinates(row, 7)));

        }
    }
}
