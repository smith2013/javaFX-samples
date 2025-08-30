package com.tetra.drools.model;
public class TestResult {
    private String testName;
    private double value;
    private boolean abnormal; // 정상 범위를 벗어났는지 여부
    // getter, setter
    public TestResult(String testName, double value, boolean abnormal) {
		// TODO Auto-generated constructor stub
    	this.testName = testName;
    	this.value = value;
    	this.abnormal= abnormal;
	}
	public String getTestName() {
		return testName;
	}
	public void setTestName(String testName) {
		this.testName = testName;
	}
	public double getValue() {
		return value;
	}
	public void setValue(double value) {
		this.value = value;
	}
	public boolean isAbnormal() {
		return abnormal;
	}
	public void setAbnormal(boolean abnormal) {
		this.abnormal = abnormal;
	}
	
}
