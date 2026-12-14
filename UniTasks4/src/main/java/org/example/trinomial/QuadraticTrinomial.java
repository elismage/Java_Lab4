package org.example.trinomial;
import java.util.Arrays;
import java.util.Objects;

public class QuadraticTrinomial {
    private static final double EPS = 1e-9;
    private double a;
    private double b;
    private double c;

    //construction
    public QuadraticTrinomial(double a, double b, double c) {
        validateLeadingCoefficient(a);
        this.a = a;
        this.b = b;
        this.c = c;
    }

    private void validateLeadingCoefficient(double a) {
        if (Math.abs(a) < EPS) {
            throw new IllegalArgumentException("'a' must not be zero.");
        }
    }


    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double getC() {
        return c;
    }

    public void setA(double a) {
        validateLeadingCoefficient(a);
        this.a = a;
    }

    public void setB(double b) {
        this.b = b;
    }

    public void setC(double c) {
        this.c = c;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        QuadraticTrinomial that = (QuadraticTrinomial) o;
        return Double.compare(a, that.a) == 0 && Double.compare(b, that.b) == 0 && Double.compare(c, that.c) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b, c);
    }

    @Override
    public String toString() {
        return "QuadraticTrinomial{" +
                "a=" + a +
                ", b=" + b +
                ", c=" + c +
                '}';
    }

    public double[] solve() {
        double discriminant = b * b - 4 * a * c;

        if (discriminant < -EPS) {
            return new double[0];
        }

        if (Math.abs(discriminant) <= EPS) {
            double result = -b / (2 * a);
            return new double[]{normalizeZero(result)};
        }

        double sqrtD = Math.sqrt(discriminant);
        double[] result = new double[]{
                normalizeZero((-b - sqrtD) / (2 * a)),
                normalizeZero((-b + sqrtD) / (2 * a))
        };
        Arrays.sort(result);
        return result;
    }
    //Для -0.0
    private double normalizeZero(double value) {
        return Math.abs(value) < EPS ? 0.0 : value;
    }
}
