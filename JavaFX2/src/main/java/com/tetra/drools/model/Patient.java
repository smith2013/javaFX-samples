package com.tetra.drools.model;
public class Patient {
    private String name;
    private int age;
    public Patient(String name, int age) {
		super();
		this.name = name;
		this.age = age;
	}
	// getter, setter
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
}