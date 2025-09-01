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
public class RCP {

    @JsonProperty("Query Priority")
    private String queryPriority;

    @JsonProperty("Quantity Limited Request")
    private String quantityLimitedRequest;

    @JsonProperty("Response Modality")
    private String responseModality;
}
