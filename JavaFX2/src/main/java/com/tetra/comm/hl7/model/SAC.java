package com.tetra.comm.hl7.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SAC {
    @JsonProperty("containerIdentifier")
    private String containerIdentifier;

    @JsonProperty("Container Type")
    private String containerType;
}
