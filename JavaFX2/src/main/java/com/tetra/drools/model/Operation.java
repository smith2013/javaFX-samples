package com.tetra.drools.model;


public class Operation {
    private String operator; // "+", "-", "*", "/"
    private double a;
    private double b;
    private double result;

    public Operation(String operator, double a, double b) {
        this.operator = operator;
        this.a = a;
        this.b = b;
    }

    public String getOperator() { return operator; }
    public double getA() { return a; }
    public double getB() { return b; }
    public double getResult() { return result; }
    public void setResult(double result) { this.result = result; }

    @Override
    public String toString() {
        return a + " " + operator + " " + b + " = " + result;
    }
}
