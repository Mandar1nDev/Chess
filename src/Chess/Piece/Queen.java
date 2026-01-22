package Chess.Piece;

import Chess.Color;
import Chess.Coordinates;

public class Queen extends Figure{
    public Queen(Color color, Coordinates coordinates) {
        super(color, coordinates);
    }


    @Override
    public char getUnicodeSymbol() {
        return color == Color.WHITE ? '♕' : '♛';
    }
}
