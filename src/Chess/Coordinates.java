package Chess;

import java.util.Objects;

public class Coordinates {
    public final Row row;
    public final Integer line;

    public Coordinates(Row row, Integer line) {
        this.row = row;
        this.line = line;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Coordinates that = (Coordinates) o;
        return row == that.row && Objects.equals(line, that.line);
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, line);
    }
}
