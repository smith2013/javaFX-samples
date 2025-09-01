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
public class NTE {
    @JsonProperty("noteText")
    private String noteText;

    @JsonProperty("Code for qualifying the comment segment type.")
    private String codeForQualifyingTheCommentSegmentType;

    @JsonProperty("noteCode")
    private String noteCode;

    @JsonProperty("Source of comment text.")
    private String sourceOfCommentText;
}
