package com.tetra.drools;



import com.tetra.drools.model.Operation;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class DroolsArithmeticExample {
    public static void main(String[] args) {
        KieServices kieServices = KieServices.Factory.get();
        KieContainer kieContainer = kieServices.getKieClasspathContainer();
        KieSession kieSession = kieContainer.newKieSession("ArithmeticKSession");

        kieSession.insert(new Operation("+", 5, 3));
        kieSession.insert(new Operation("-", 10, 4));
        kieSession.insert(new Operation("*", 7, 6));
        kieSession.insert(new Operation("/", 20, 5));
        kieSession.insert(new Operation("/", 20, 0)); // divide by zero → 룰 미적용

        kieSession.fireAllRules();
        kieSession.dispose();
    }
}
