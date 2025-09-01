package com.tetra.comm.hl7.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HL7C8kMessage {

    @JsonProperty("SPM")
    private SPM spm;

    @JsonProperty("Results")
    private List<Result> results;

    @JsonProperty("MSH")
    private MSH msh;

    @JsonProperty("SAC")
    private SAC sac;

    @JsonProperty("PID")
    private PID pid;
    
}
