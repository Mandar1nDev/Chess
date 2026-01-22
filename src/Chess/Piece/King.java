package Chess.Piece;

import Chess.Color;
import Chess.Coordinates;

public class King extends Figure{
    public King(Color color, Coordinates coordinates) {
        super(color, coordinates);
    }


    @Override
    public char getUnicodeSymbol() {
        return color == Color.WHITE ? '♔' : '♚';
    }
}
