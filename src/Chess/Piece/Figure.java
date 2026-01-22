package Chess.Piece;

import Chess.Color;
import Chess.Coordinates;

public abstract class Figure {
    public final Color color;
    public Coordinates coordinates;

    public Figure(Color color, Coordinates coordinates) {
        this.color = color;
        this.coordinates = coordinates;
    }
    public abstract char getUnicodeSymbol();
}
