package org.example.functions;

public class RationalFunction implements SingleArgumentFunction {
    private final double a, b, c, d, left, right;

    public RationalFunction(double a, double b, double c, double d, double left, double right) {
        if (left > right) throw new IllegalArgumentException("Invalid interval");
        if (c == 0 && d == 0) throw new IllegalArgumentException("Denominator is zero");
        if (c != 0 && -d / c >= left && -d / c <= right) {
            throw new IllegalArgumentException("Division by zero on [left; right]");
        }
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.left = left;
        this.right = right;
    }

    @Override
    public double calculate(double x) {
        if (x < left || x > right) throw new IllegalArgumentException("x out of bounds");
        return (a * x + b) / (c * x + d);
    }

    @Override public double getLeftBound() { return left; }
    @Override public double getRightBound() { return right; }
}