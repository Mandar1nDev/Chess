package Chess;

public class BoardRender {
    public void render(Board panel){
        for (Row row: Row.values()) {
            for (int line = 0; line <= 8; line++) {
                if (panel.board.containsKey(new Coordinates(row, line))){
                    System.out.print();
                }
            }
        }
    }
}
