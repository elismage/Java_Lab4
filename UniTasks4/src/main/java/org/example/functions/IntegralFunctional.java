package org.example.functions;

public class IntegralFunctional<T extends SingleArgumentFunction> implements Functional<T> {
    private final double a;
    private final double b;

    public IntegralFunctional(double a, double b) {
        if (a > b) throw new IllegalArgumentException("Invalid integration limits");
        this.a = a;
        this.b = b;
    }

    @Override
    public double evaluate(T f) {
        if (a < f.getLeftBound() || b > f.getRightBound()) {
            throw new IllegalArgumentException("Integration interval is outside function domain");
        }
        int n = 1000;
        double h = (b - a) / n;
        double sum = 0.0;
        for (int i = 0; i < n; i++) {
            sum += f.calculate(a + h * (i + 0.5));
        }
        return sum * h;
    }
}