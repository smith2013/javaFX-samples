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
public  class Result {
    @JsonProperty("OBX")
    private OBX obx;

    @JsonProperty("TCD")
    private TCD tcd;

    @JsonProperty("TQ1")
    private TQ1 tq1;

    @JsonProperty("OBR")
    private OBR obr;

    @JsonProperty("NTE")
    private NTE nte;

    @JsonProperty("SID")
    private SID sid;
}