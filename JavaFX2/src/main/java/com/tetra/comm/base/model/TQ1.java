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
public class TQ1 {
	@JsonProperty("Set ID")
    private String setID;
	@JsonProperty("Priority")
    private String priority;

    // Getters and Setters
}
