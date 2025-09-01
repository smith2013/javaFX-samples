package com.tetra.comm.base.model;

import java.util.List;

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
public class HL7ResultMessage  implements IHL7Message {
	@JsonProperty("MSH")
    private MSH msh;
	@JsonProperty("PID")
    private PID pid;
	@JsonProperty("SPM")
    private SPM spm;
	@JsonProperty("SAC")
    private SAC sac;
	@JsonProperty("OBR")
    private List<OBR> obr;
	@JsonProperty("TQ1")
    private List<TQ1> tq1;
	@JsonProperty("OBX")
    private List<OBX> obx;
	@JsonProperty("TCD")
    private List<TCD> tcd;
	@JsonProperty("SID")
    private List<SID> sid;
	@JsonProperty("NTE")
    private List<NTE> nte;

    // Getters and Setters
}
