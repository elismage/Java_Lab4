package org.example.functions;
//Любой класс который реализует SingleArgumentFunction!//
public interface Functional<T extends SingleArgumentFunction> {
    double evaluate(T function);
}