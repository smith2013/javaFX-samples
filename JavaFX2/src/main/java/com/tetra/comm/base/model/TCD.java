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
public class TCD {
	@JsonProperty("Universal Service Identifier")
    private String universalServiceIdentifier;
	@JsonProperty("Test Code Detail")
    private String testCodeDetail;

    // Getters and Setters
}
