package com.tetra.comm.base.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SID {
	@JsonProperty("Set ID")
    private String setID;
	@JsonProperty("ID components")
    private List<String> idComponents;
	@JsonProperty("Sub ID")
    private String subID;
	@JsonProperty("Order ID")
    private String orderID;
	@JsonProperty("Another ID")
	private String anotherID;

    // Getters and Setters
	
	public static void main(String [] args) {
		SID sid = new SID();
		
	}
}
