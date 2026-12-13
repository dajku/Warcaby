package pl.warcaby.protocol;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MoveParserTest {

    @Test
    void parsesSimpleMove() {
        ParsedMove move = MoveParser.parse("A3-B4");

        assertEquals(0, move.getFromCol());
        assertEquals(2, move.getFromRow());
        assertEquals(1, move.getToCol());
        assertEquals(3, move.getToRow());
    }

    @Test
    void rejectsMoveWithoutDash() {
        assertThrows(IllegalArgumentException.class, () -> MoveParser.parse("A3B4"));
    }

    @Test
    void rejectsColumnOutsideBoard() {
        assertThrows(IllegalArgumentException.class, () -> MoveParser.parse("I3-B4"));
    }

    @Test
    void rejectsRowTooHigh() {
        assertThrows(IllegalArgumentException.class, () -> MoveParser.parse("A9-B4"));
    }

    @Test
    void rejectsRowZero() {
        assertThrows(IllegalArgumentException.class, () -> MoveParser.parse("A0-B4"));
    }

    @Test
    void rejectsEmptyText() {
        assertThrows(IllegalArgumentException.class, () -> MoveParser.parse(""));
    }

    @Test
    void rejectsNull() {
        assertThrows(IllegalArgumentException.class, () -> MoveParser.parse(null));
    }


}
