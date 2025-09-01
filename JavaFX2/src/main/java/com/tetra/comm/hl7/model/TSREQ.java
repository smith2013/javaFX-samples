package com.tetra.comm.hl7.model;

import ca.uhn.hl7v2.model.v25.segment.*;
import ca.uhn.hl7v2.parser.DefaultModelClassFactory;
import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.model.*;

public class TSREQ extends AbstractMessage {

    public TSREQ() {
        super(new DefaultModelClassFactory());
        init();
    }

    private void init() {
        try {
            this.add(MSH.class, false, false);
            this.add(PID.class, true, false);
            this.add(QPD.class,true, false);
            // 필요한 다른 세그먼트 추가
            // this.add(CustomSegment.class, true, false);
        } catch (HL7Exception e) {
            log.error("Unexpected error creating TSREQ - this is probably a bug in the source code generator.", e);
        }
    }

	    public MSH getMSH() {
	        return getTyped("MSH", MSH.class);
	    }
	
	    public PID getPID() {
	        return getTyped("PID", PID.class);
	    }
    // 필요한 다른 세그먼트 접근자 추가
}
