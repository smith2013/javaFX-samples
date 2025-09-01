package com.tetra.comm.base.drools;


public class Measurement {
    private String id;
    private String val;

    public Measurement(String id, String val) {
        this.id = id;
        this.val = val;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getVal() {
        return val;
    }

    public void setVal(String val) {
        this.val = val;
    }
}
