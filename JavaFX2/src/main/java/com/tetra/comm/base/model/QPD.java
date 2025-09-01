package com.tetra.comm.base.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * QPD-1 TSREQ - R Message name, fixed string TSREQ .
QPD-2 String - O Query tag to identify the query.
QPD-3 String /
Complex

- R If using barcodes (default), this is a string field containing the Sample ID.
If samples are identified by sequence number, this is a complex field:
QPD-3.1 String - R/O Must be empty if samples are identified by sequence number, and a

sequence number is sent in QPD-3.2.

QPD-3.2 String - O/R Sequence number. (Max. value = 60,000.) Only used if samples are
identified by sequence number, and the sample has no barcode.
u For details of sequence numbers, see Identifying patient samples by
sequence number (p. 425).

QPD-4 Field contains no data.
QPD-5 String - R Rack ID, as visible on control unit
QPD-6 String - R Position on rack
QPD-7 Field contains no data.
QPD-8 Field contains no data.
QPD-9 Field contains no data.
y Query parameter segment - QPD - for a test selection inquiry

11 HL7 text content

Roche Diagnostics
cobas® 8000 data manager · Software version 1.06.01 · Host Interface Manual · Version 16

HL7 text content 263

QPD-10 String - R Rack type as assigned to a specific sample type on the cobas® 8000
modular analyzer series instrument. Depending on the version and
modules installed, not all of these types may be available on any particular
system.
S1 Serum / Plasma
S2 Urine
S3 Cerebrospinal Fluid
S4 Supernatant
S5 Other fluids
S6 Whole blood
S7 Oral fluids (Saliva)
S8 Hemolysate (only supported by e 801 module)
S9 Amniotic fluid (only supported by e 801 module)
SA Processed stool (only supported by e 801 module)
S0 No specimen assigned (only used for messages from data
manager).
QPD-11 String - R Sample container type.
o SC Standard cup
o MC Micro cup
o NST0 Non-standard tube
o FBT1 False bottom tube 1
o FBT2 False bottom tube 2
o FBT3 False bottom tube 3
o <Empty> Unknown cup type
If the host sends no container type value, then data manager sends no
value to the control unit.
u For details on how these values are handled, see Sample container
types (p. 57)
QPD-12 String - R Kind. A two-character code.

o R1 Query for 1st measurement (Initial run)
o R2 Rerun query

QPD-13 String - R Code indicating the sample priority.

o S STAT sample
o R Routine sample
Field Comp. Value Host DM Description

y Query parameter segment - QPD - for a test selection inquiry
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QPD {

	 @JsonProperty("Message Query Name")
	    private String messageQueryName; // QPD-1, fixed string TSREQ

	    @JsonProperty("Query Tag")
	    private String queryTag; // QPD-2, optional string field

	    @JsonProperty("Sample ID")
	    private String sampleID; // QPD-3.1, required/optional depending on the identification method

	    @JsonProperty("Sequence Number")
	    private String sequenceNumber; // QPD-3.2, optional/recommended if Sample ID is not used

	    @JsonProperty("Rack ID")
	    private String rackID; // QPD-5, required string field

	    @JsonProperty("Position on Rack")
	    private String positionOnRack; // QPD-6, required string field
	    
	    @JsonProperty("Rack Type")
	    private String rackType; // QPD-10, required string field

	    @JsonProperty("Sample Container Type")
	    private String sampleContainerType; // QPD-11, required string field

	    @JsonProperty("Kind")
	    private String kind; // QPD-12, required string field

	    @JsonProperty("Sample Priority")
	    private String samplePriority; // QPD-13, required string field
}