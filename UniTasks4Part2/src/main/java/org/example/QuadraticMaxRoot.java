package org.example;

import org.example.trinomial.QuadraticTrinomial;
import java.util.NoSuchElementException;
import java.util.Objects;


public class QuadraticMaxRoot {
    private final QuadraticTrinomial trinomial;

    public QuadraticMaxRoot(QuadraticTrinomial trinomial) {
        this.trinomial = Objects.requireNonNull(trinomial, "Trinomial must not be null.");
    }

    public QuadraticTrinomial getTrinomial() {
        return trinomial;
    }

    public double getMaxRoot() {
        double[] roots = trinomial.solve();
        if (roots.length == 0) {
            throw new NoSuchElementException("The equation has no real roots.");
        }
        return roots[roots.length - 1];
    }
}