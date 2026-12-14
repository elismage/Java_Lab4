package org.example;

import org.example.functions.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FunctionsAndFunctionalsTest {
    private static final double DELTA = 1e-5;

    @Test
    void testFunctions() {
        LinearFunction lin = new LinearFunction(2, 1, 0, 5);
        assertEquals(7.0, lin.calculate(3), DELTA);
        assertThrows(IllegalArgumentException.class, () -> lin.calculate(6));

        SinFunction sin = new SinFunction(2, 1, 0, Math.PI);
        assertEquals(2.0, sin.calculate(Math.PI / 2), DELTA);

        ExpFunction exp = new ExpFunction(1, 0, 0, 2);
        assertEquals(1.0, exp.calculate(0), DELTA);

        RationalFunction rat = new RationalFunction(2, 2, 1, 1, 0, 5);
        assertEquals(2.0, rat.calculate(2), DELTA);
        assertThrows(IllegalArgumentException.class, () -> new RationalFunction(1, 0, 1, 0, -1, 1));
    }

    @Test
    void testFunctionals() {
        LinearFunction lin = new LinearFunction(2, 0, 0, 4); // f(x) = 2x на [0; 4]

        Functional<LinearFunction> sumFunc = new EndsAndMidpointSumFunctional<>();
        assertEquals(12.0, sumFunc.evaluate(lin), DELTA); // 0 + 8 + 4

        Functional<LinearFunction> intFunc = new IntegralFunctional<>(0, 4);
        assertEquals(16.0, intFunc.evaluate(lin), DELTA); // интеграл 2x от 0 до 4 = 16

        Functional<LinearFunction> badIntFunc = new IntegralFunctional<>(-1, 4);
        assertThrows(IllegalArgumentException.class, () -> badIntFunc.evaluate(lin));
    }
}