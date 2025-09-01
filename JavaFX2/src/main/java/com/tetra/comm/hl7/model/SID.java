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
public class SID {
    @JsonProperty("Order ID")
    private String orderId;

    @JsonProperty("Another ID")
    private String anotherId;

    @JsonProperty("Sub ID")
    private String subId;

    @JsonProperty("Set ID")
    private String setId;
}