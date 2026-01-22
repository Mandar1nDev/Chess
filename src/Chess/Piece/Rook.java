package Chess.Piece;

import Chess.Color;
import Chess.Coordinates;

public class Rook extends Figure{
    public Rook(Color color, Coordinates coordinates) {
        super(color, coordinates);
    }

    @Override
    public char getUnicodeSymbol() {
        return color == Color.WHITE ? '♖' : '♜';
    }
}
