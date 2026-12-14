package org.example;

import org.example.trinomial.QuadraticTrinomial;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class QuadraticTrinomialTest {
    private static final double DELTA = 1e-9;

    @Test
    void testTwoRootsPositiveA() {
        // x^2 - 5x + 6 = 0 -> корни 2 и 3
        QuadraticTrinomial trinomial = new QuadraticTrinomial(1, -5, 6);
        assertArrayEquals(new double[]{2.0, 3.0}, trinomial.solve(), DELTA);
    }

    @Test
    void testTwoRootsNegativeA() {
        // -2x^2 + 4x + 6 = 0 -> корни -1 и 3 (проверка сортировки при a < 0)
        QuadraticTrinomial trinomial = new QuadraticTrinomial(-2, 4, 6);
        assertArrayEquals(new double[]{-1.0, 3.0}, trinomial.solve(), DELTA);
    }

    @Test
    void testOneRoot() {
        // x^2 - 4x + 4 = 0 -> один корень 2
        QuadraticTrinomial trinomial = new QuadraticTrinomial(1, -4, 4);
        assertArrayEquals(new double[]{2.0}, trinomial.solve(), DELTA);
    }

    @Test
    void testZeroRootNormalization() {
        // 5x^2 = 0 -> один корень 0.0 (проверка отсутствия -0.0)
        QuadraticTrinomial trinomial = new QuadraticTrinomial(5, 0, 0);
        double[] roots = trinomial.solve();
        assertArrayEquals(new double[]{0.0}, roots, DELTA);
        assertEquals(0, Double.compare(0.0, roots[0]));
    }

    @Test
    void testNoRealRoots() {
        // x^2 + 2x + 5 = 0 -> D < 0, пустой массив
        QuadraticTrinomial trinomial = new QuadraticTrinomial(1, 2, 5);
        assertEquals(0, trinomial.solve().length);
    }

    @Test
    void testIncompleteTrinomialZeroB() {
        // x^2 - 9 = 0 -> корни -3 и 3
        QuadraticTrinomial trinomial = new QuadraticTrinomial(1, 0, -9);
        assertArrayEquals(new double[]{-3.0, 3.0}, trinomial.solve(), DELTA);
    }

    @Test
    void testIncompleteTrinomialZeroC() {
        // x^2 + 3x = 0 -> корни -3 и 0
        QuadraticTrinomial trinomial = new QuadraticTrinomial(1, 3, 0);
        assertArrayEquals(new double[]{-3.0, 0.0}, trinomial.solve(), DELTA);
    }

    @Test
    void testConstructorZeroAThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> new QuadraticTrinomial(0, 2, 3));
    }

    @Test
    void testSetterZeroAThrowsException() {
        QuadraticTrinomial trinomial = new QuadraticTrinomial(1, 2, 3);
        assertThrows(IllegalArgumentException.class, () -> trinomial.setA(0));
    }
}