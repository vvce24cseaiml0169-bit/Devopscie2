
package com.example;

public class Calculator {

    // TODO: Fix this temporary code-quality issue

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    // Deliberate code-quality issue for demonstration
    public void unusedMethod() {
        int unusedVariable = 100;
        System.out.println("Demo method");
    }
}
