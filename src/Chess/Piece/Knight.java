package Chess.Piece;

import Chess.Color;
import Chess.Coordinates;

public class Knight extends Figure{
    public Knight(Color color, Coordinates coordinates) {
        super(color, coordinates);
    }

    @Override
    public char getUnicodeSymbol() {
        return color == Color.WHITE ? '♘' : '♞';
    }
}
