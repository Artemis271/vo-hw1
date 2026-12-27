package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    @Test void calculatesRemainingMinutes() {
        assertEquals(115, Main.minutesUntilGoal(300, 185));
    }
    @Test void neverReturnsNegativeRemainingTime() {
        assertEquals(0, Main.minutesUntilGoal(120, 200));
    }
    @Test void rejectsNegativeInput() {
        assertThrows(IllegalArgumentException.class, () -> Main.minutesUntilGoal(60, -1));
    }
}
