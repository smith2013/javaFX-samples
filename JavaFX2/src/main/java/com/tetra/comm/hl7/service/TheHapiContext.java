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

public class TheHapiContext {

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
		
		/*
		 * The context is the "one stop shop" for configuring and instantiating
		 * HAPI's rich toolset. The other example pages will explain in detail 
		 * how to use these features, so here we'll just focus on the HAPI context 
		 * itself. 
		 */
		
		/*
		 * As a simple example, let's configure this context to have message 
		 * validation disabled. 
		 */
		ctx.setValidationRuleBuilder(new NoValidationBuilder());
		
		/*
		 * We can now use this context as much as we want, and it's configuration
		 * will be applied every time.
		 * 
		 * Here we create two servers on ports 8080 and 8081.
		 */
//		HL7Service server1 = ctx.newServer(8080, false);
//		HL7Service server2 = ctx.newServer(8081, false);
//		
		/*
		 * If we want these servers to have different configurations, we just
		 * use a separate context for each server. 
		 */
		HapiContext ctx1 = new DefaultHapiContext();
		ctx1.setValidationRuleBuilder(new NoValidationBuilder());
		HL7Service server1 = ctx1.newServer(8080, false);
		try {
			server1.start();
			server1.getExecutorService().awaitTermination(365, TimeUnit.DAYS);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
//		
//		HapiContext ctx2 = new DefaultHapiContext();
//		ctx2.setValidationRuleBuilder(new DefaultValidationBuilder());
//		server2 = ctx2.newServer(8081, false);
//
//		/*
//		 * Many of HAPI's internal tasks rely on background threads to
//		 * do work (in particular, HL7 servers require several execution
//		 * threads). HAPI uses the "java.util.concurrent.ExecutorService"
//		 * facility to schedule background work. 
//		 * 
//		 * By default all instances of DefaultHapiContext will share a 
//		 * single thread pool executor instance. This should be fine for 
//		 * most use cases as the shared shared executor will grow as needed
//		 * and close completely when it isn't.
//		 * 
//		 * You can override this if you want different behaviour. 
//		 */
//		ctx = new DefaultHapiContext();
//		ctx.setExecutorService(Executors.newCachedThreadPool());
//		
//		try {
//			Connection client1= ctx.newClient("localhost", 8080, false);
//			System.out.println(client1.getRemoteAddress().getHostAddress());
//		} catch (HL7Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		/*
//		 * See the rest of the examples for more information on how to 
//		 * use the context:
//		 * http://hl7api.sourceforge.net/devbyexample.html
//		 */


	}

}