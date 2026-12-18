package org.example;

import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;
import static org.junit.jupiter.api.Assertions.*;
import org.example.trinomial.QuadraticTrinomial;

class QuadraticMaxRootSolverTest {
    private static final double DELTA = 1e-9;

    @Test
    void testTwoRootsReturnsMax() {
        QuadraticMaxRoot solver = new QuadraticMaxRoot(new QuadraticTrinomial(1, -5, 6));
        assertEquals(3.0, solver.getMaxRoot(), DELTA);
    }

    @Test
    void testOneRootReturnsIt() {
        QuadraticMaxRoot solver = new QuadraticMaxRoot(new QuadraticTrinomial(1, -4, 4));
        assertEquals(2.0, solver.getMaxRoot(), DELTA);
    }

    @Test
    void testNoRootsThrowsException() {
        QuadraticMaxRoot solver = new QuadraticMaxRoot(new QuadraticTrinomial(1, 1, 1));
        assertThrows(NoSuchElementException.class, solver::getMaxRoot);
    }
}