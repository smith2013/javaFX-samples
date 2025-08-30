package com.tetra.drools.model;

public class Diagnosis {
    private String disease;
    private String recommendation;
    private boolean finalized = false; // 진단이 최종 확정되었는지 여부
    // getter, setter
	public String getDisease() {
		return disease;
	}
	public void setDisease(String disease) {
		this.disease = disease;
	}
	public String getRecommendation() {
		return recommendation;
	}
	public void setRecommendation(String recommendation) {
		this.recommendation = recommendation;
	}
	public boolean isFinalized() {
		return finalized;
	}
	public void setFinalized(boolean finalized) {
		this.finalized = finalized;
	}
}