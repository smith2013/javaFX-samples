package com.tetra.drools.model;


public class ArithmeticFact {
    private double leftValue;
    private double rightValue;
    private String operator;
    private double result;

    // 생성자
    public ArithmeticFact(double leftValue, double rightValue, String operator) {
        this.leftValue = leftValue;
        this.rightValue = rightValue;
        this.operator = operator;
    }

    // Getter와 Setter
    public double getLeftValue() { return leftValue; }
    public void setLeftValue(double leftValue) { this.leftValue = leftValue; }

    public double getRightValue() { return rightValue; }
    public void setRightValue(double rightValue) { this.rightValue = rightValue; }

    public String getOperator() { return operator; }
    public void setOperator(String operator) { this.operator = operator; }

    public double getResult() { return result; }
    public void setResult(double result) { this.result = result; }

    @Override
    public String toString() {
        return leftValue + " " + operator + " " + rightValue + " = " + result;
    }
}