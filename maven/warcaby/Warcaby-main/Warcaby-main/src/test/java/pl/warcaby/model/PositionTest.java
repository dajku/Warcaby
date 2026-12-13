package pl.warcaby.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Testy klasy Position.
 */
class PositionTest {

    @Test
    void shouldParseAlgebraicNotationCorrectly() {
        Position a3 = Position.fromAlgebraic("A3");
        assertEquals(2, a3.getRow());
        assertEquals(0, a3.getCol());
        assertEquals("A3", a3.toAlgebraic());

        Position h8 = Position.fromAlgebraic("h8");
        assertEquals(7, h8.getRow());
        assertEquals(7, h8.getCol());
        assertEquals("H8", h8.toAlgebraic());
    }

    @Test
    void shouldThrowForInvalidAlgebraicNotation() {
        assertThrows(IllegalArgumentException.class, () -> Position.fromAlgebraic(null));
        assertThrows(IllegalArgumentException.class, () -> Position.fromAlgebraic(""));
        assertThrows(IllegalArgumentException.class, () -> Position.fromAlgebraic("I1"));
        assertThrows(IllegalArgumentException.class, () -> Position.fromAlgebraic("A9"));
        assertThrows(IllegalArgumentException.class, () -> Position.fromAlgebraic("A0"));
    }

    @Test
    void shouldIdentifyDarkAndLightSquares() {
        assertTrue(Position.fromAlgebraic("A1").isDarkSquare());
        assertTrue(Position.fromAlgebraic("A3").isDarkSquare());
        assertTrue(Position.fromAlgebraic("B4").isDarkSquare());
        assertFalse(Position.fromAlgebraic("A2").isDarkSquare());
        assertFalse(Position.fromAlgebraic("B1").isDarkSquare());
    }
}