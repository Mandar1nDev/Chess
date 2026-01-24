package Chess;

import Chess.Piece.Figure;

public class BoardRender {
    private final static String ANSI_RESET = "\u001B[0m";
    private final static String WHITE_BACKGROUND = "\u001B[47m";
    private final static String BLACK_BACKGROUND = "\u001B[100m";
    private final static String BLACK_FIGURE_COLOR = "\u001B[30m";
    private final static String WHITE_FIGURE_COLOR = "\u001B[97m";
    public void render(Board board) {
        for (int line = 8; line >= 1; line--){
            String sym = " ";
            for (Row row: Row.values())  {
                Coordinates coordinates = new Coordinates(row, line);
                if(board.isEmptySquare(coordinates)) {
                    sym += getSpriteForEmptySquare(coordinates);
                }
                else{
                    sym += getSpriteForPiece (coordinates, board.getPiece(coordinates));
                }
            }
            System.out.println(sym);
        }
    }

    private boolean isSquareBlack(Coordinates coordinates) {
        return (coordinates.line + coordinates.row.ordinal()) % 2 == 0;
    }
    private String getBackGround(String string, Color color, boolean isSquareBlack) {
        String result = string;

        if (color == Color.WHITE) result = WHITE_FIGURE_COLOR + result;
        else result = BLACK_FIGURE_COLOR + result;

        if (!isSquareBlack)result = BLACK_BACKGROUND + result;
        else result = WHITE_BACKGROUND + result;

        return result + ANSI_RESET;
    }

    private String getSpriteForEmptySquare(Coordinates coordinates){
        return getBackGround( "   ", Color.WHITE, isSquareBlack(coordinates));
    }
    private String getSpriteForPiece(Coordinates coordinates, Figure figure){
        String s = figure.getSymbol();
        return getBackGround(" " + s + " ", figure.color, isSquareBlack(figure.coordinates));
    }
}
