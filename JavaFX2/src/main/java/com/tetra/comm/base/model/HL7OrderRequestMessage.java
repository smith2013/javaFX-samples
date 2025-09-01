package com.tetra.comm.base.model;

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
public class HL7OrderRequestMessage implements IHL7Message {

	    @JsonProperty("MSH")
	    private MSH msh;

	    @JsonProperty("QPD")
	    private QPD qpd;

	    @JsonProperty("RCP")
	    private RCP rcp;

	    // Getters and Setters
	

}
