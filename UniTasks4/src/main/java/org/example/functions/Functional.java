package org.example.functions;

public interface Functional<T extends SingleArgumentFunction> {
    double evaluate(T function);
}