package com.tetra.hl7.service;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import ca.uhn.hl7v2.DefaultHapiContext;
import ca.uhn.hl7v2.HL7Exception;
import ca.uhn.hl7v2.HapiContext;
import ca.uhn.hl7v2.app.Connection;
import ca.uhn.hl7v2.app.HL7Service;
import ca.uhn.hl7v2.validation.builder.support.DefaultValidationBuilder;
import ca.uhn.hl7v2.validation.builder.support.NoValidationBuilder;

public class TheHapiContext2 {

	/**
	 * Introducing the HAPI context
	 */
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		
		/*
		 * Since HAPI 2.1, before using most parts of HAPI you sould create a context
		 * object. The HAPI Context acts as a central place for configuration and
		 * instantiation of HAPI objects.
		 * 
		 * Contructing one is simple:
		 */
		HapiContext ctx = new DefaultHapiContext();
		
		

		ctx.setExecutorService(Executors.newCachedThreadPool());
		
		try {
			Connection client1= ctx.newClient("localhost", 8080, false);
			client1.getExecutorService().execute( ()->{System.out.println("Test");});
			System.out.println(client1.getRemoteAddress().getHostAddress());
		} catch (HL7Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		/*
		 * See the rest of the examples for more information on how to 
		 * use the context:
		 * http://hl7api.sourceforge.net/devbyexample.html
		 */


	}

}