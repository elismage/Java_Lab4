package org.example.functions;

public class EndsAndMidpointSumFunctional<T extends SingleArgumentFunction> implements Functional<T> {
    @Override
    public double evaluate(T f) {
        double a = f.getLeftBound();
        double b = f.getRightBound();
        return f.calculate(a) + f.calculate(b) + f.calculate((a + b) / 2.0);
    }
}