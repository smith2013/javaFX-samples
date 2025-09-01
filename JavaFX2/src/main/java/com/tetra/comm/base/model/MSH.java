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
public class MSH {
	  @JsonProperty("Encoding Characters")
	    private String encodingCharacters;

	    @JsonProperty("Sending Application")
	    private String sendingApplication;

	    @JsonProperty("Sending Facility")
	    private String sendingFacility;

	    @JsonProperty("Receiving Application")
	    private String receivingApplication;

	    @JsonProperty("Receiving Facility")
	    private String receivingFacility;

	    @JsonProperty("Date/Time Of Message")
	    private String dateTimeOfMessage;

	    @JsonProperty("Security")
	    private String security;

	    @JsonProperty("Message Type")
	    private String messageType;

	    @JsonProperty("Message Control ID")
	    private String messageControlID;

	    @JsonProperty("Processing ID")
	    private String processingID;

	    @JsonProperty("Version ID")
	    private String versionID;
    // Getters and Setters
}
