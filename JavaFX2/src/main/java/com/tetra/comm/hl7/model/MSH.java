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
public class MSH {
    @JsonProperty("Processing ID")
    private String processingId;

    @JsonProperty("messageType")
    private String messageType;

    @JsonProperty("messageTrigger")
    private String messageTrigger;

    @JsonProperty("Version ID")
    private String versionId;

    @JsonProperty("receivingApplication")
    private String receivingApplication;

    @JsonProperty("sendingApplication")
    private String sendingApplication;

    @JsonProperty("sendingFacility")
    private String sendingFacility;

    @JsonProperty("dateTimeOfMessage")
    private String dateTimeOfMessage;
}