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
public class NTE {
	@JsonProperty("Set ID")
    private String setID;
	@JsonProperty("Source of Comment")
    private String sourceOfComment;
	@JsonProperty("Comment")
    private String comment;

    // Getters and Setters
}
