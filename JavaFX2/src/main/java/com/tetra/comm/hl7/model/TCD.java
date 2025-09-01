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
public class TCD {
    @JsonProperty("Universal Service Identifier.")
    private String universalServiceIdentifier;

    @JsonProperty("Auto-dilution factor.")
    private String autoDilutionFactor;
}