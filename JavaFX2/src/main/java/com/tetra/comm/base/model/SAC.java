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
public class SAC {
	@JsonProperty("Container Identifier")
    private String containerIdentifier;
	@JsonProperty("Container Type")
    private String containerType;

    // Getters and Setters
}
