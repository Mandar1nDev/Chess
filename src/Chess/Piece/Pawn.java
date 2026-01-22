package Chess.Piece;

import Chess.Color;
import Chess.Coordinates;

public class Pawn extends Figure{
    public Pawn(Color color, Coordinates coordinates) {
        super(color, coordinates);
    }

    @Override
    public char getUnicodeSymbol() {
        return color == Color.WHITE ? '♙' : '♟';
    }
}
