package org.example.functions;

public class SinFunction implements SingleArgumentFunction {
    private final double a, b, left, right;

    public SinFunction(double a, double b, double left, double right) {
        if (left > right) throw new IllegalArgumentException("Invalid interval");
        this.a = a;
        this.b = b;
        this.left = left;
        this.right = right;
    }

    @Override
    public double calculate(double x) {
        if (x < left || x > right) throw new IllegalArgumentException("x out of bounds");
        return a * Math.sin(b * x);
    }

    @Override public double getLeftBound() { return left; }
    @Override public double getRightBound() { return right; }
}