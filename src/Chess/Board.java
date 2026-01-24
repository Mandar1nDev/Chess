package Chess;

import Chess.Piece.*;

import java.util.HashMap;

public class Board {
    public HashMap<Coordinates, Figure> board = new HashMap<>();

    public void setFigure(Coordinates coordinates, Figure figure) {
        figure.coordinates = coordinates;
        board.put(coordinates, figure);
    }

    public void setDefaultPosition() {
        for (Row row : Row.values()) {
            // pawns
            setFigure(new Coordinates(row, 2), new Pawn(Color.WHITE, new Coordinates(row, 2)));
            setFigure(new Coordinates(row, 7), new Pawn(Color.BLACK, new Coordinates(row, 7)));
        }
        // rooks
        setFigure(new Coordinates(Row.A, 1), new Rook(Color.WHITE, new Coordinates(Row.A,1)));
        setFigure(new Coordinates(Row.H, 1), new Rook(Color.WHITE, new Coordinates(Row.H,1)));
        setFigure(new Coordinates(Row.A, 8), new Rook(Color.BLACK, new Coordinates(Row.A,8)));
        setFigure(new Coordinates(Row.H, 8), new Rook(Color.BLACK, new Coordinates(Row.H,8)));
        // knight
        setFigure(new Coordinates(Row.B, 1), new Knight(Color.WHITE, new Coordinates(Row.B, 1)));
        setFigure(new Coordinates(Row.G, 1), new Knight(Color.WHITE, new Coordinates(Row.G,1)));
        setFigure(new Coordinates(Row.B, 8), new Knight(Color.BLACK, new Coordinates(Row.B, 8)));
        setFigure(new Coordinates(Row.G, 8), new Knight(Color.BLACK, new Coordinates(Row.G,8)));
        // bishop
        setFigure(new Coordinates(Row.C, 1), new Bishop(Color.WHITE, new Coordinates(Row.C, 1)));
        setFigure(new Coordinates(Row.F, 1), new Bishop(Color.WHITE, new Coordinates(Row.F,1)));
        setFigure(new Coordinates(Row.C, 8), new Bishop(Color.BLACK, new Coordinates(Row.C, 8)));
        setFigure(new Coordinates(Row.F, 8), new Bishop(Color.BLACK, new Coordinates(Row.F,8)));
        // queens
        setFigure(new Coordinates(Row.D, 1), new Queen(Color.WHITE, new Coordinates(Row.D, 1)));
        setFigure(new Coordinates(Row.D, 8), new Queen(Color.BLACK, new Coordinates(Row.D,8)));
        //king
        setFigure(new Coordinates(Row.E, 1), new King(Color.WHITE, new Coordinates(Row.E, 1)));
        setFigure(new Coordinates(Row.E, 8), new King(Color.BLACK, new Coordinates(Row.E,8)));
    }
    public Figure getPiece(Coordinates coordinates){
        return board.get(coordinates);
    }

    public boolean isEmptySquare(Coordinates coordinates){
        return !board.containsKey(coordinates);
    }
    public String getSymbolOfFigure(Coordinates coordinates){
        return board.get(coordinates).getSymbol();
    }
}
