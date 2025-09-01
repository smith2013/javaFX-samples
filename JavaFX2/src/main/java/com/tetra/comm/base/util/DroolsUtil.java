package com.tetra.comm.base.util;

import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;


import java.util.Map;

public class DroolsUtil {

    private static final KieContainer kContainer;
    private static final Map<String, KieSession> kieSessions;

    static {
        KieServices ks = KieServices.Factory.get();
        kContainer = ks.getKieClasspathContainer();
        kieSessions = Map.of(
            "ksession-rules", kContainer.newKieSession("ksession-rules"),
            "ksession-other-rules", kContainer.newKieSession("ksession-other-rules")
        );
    }

    public static void applyRules(Object object, String sessionName) {
        KieSession kSession = getKieSession(sessionName);
        kSession.insert(object);
        kSession.fireAllRules();
    }

    private static KieSession getKieSession(String sessionName) {
        KieSession kSession = kieSessions.get(sessionName);
        if (kSession == null) {
            throw new IllegalArgumentException("No KieSession found for name: " + sessionName);
        }
        return kSession;
    }

    public static void disposeAll() {
        kieSessions.values().forEach(KieSession::dispose);
    }
}
