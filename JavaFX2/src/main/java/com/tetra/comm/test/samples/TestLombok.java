package com.tetra.comm.test.samples;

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
public class TestLombok {
    
    private  String name;

    public static void main(String[] args) {
    	TestLombok test = new TestLombok("Lombok Test");
        System.out.println(test.getName());
    }
}
