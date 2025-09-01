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
public  class SPM {
    @JsonProperty("specimenId")
    private String specimenId;

    @JsonProperty("specimenType")
    private String specimenType;

    @JsonProperty("collectionDate")
    private String collectionDate;
}