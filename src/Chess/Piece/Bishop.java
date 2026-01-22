package Chess.Piece;

import Chess.Color;
import Chess.Coordinates;

public class Bishop extends Figure{
    public Bishop(Color color, Coordinates coordinates) {
        super(color, coordinates);
    }

    @Override
    public char getUnicodeSymbol() {
        return color == Color.WHITE ? '♗' : '♝';
    }
}
