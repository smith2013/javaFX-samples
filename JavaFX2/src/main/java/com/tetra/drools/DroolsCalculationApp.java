package com.tetra.drools;

import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import com.tetra.drools.model.*;

public class DroolsCalculationApp {

    public static void main(String[] args) {
        // ANTLR4 파서 활성화 (JVM 시작 시 옵션으로 설정하는 것이 일반적입니다)
        // System.setProperty("drools.drl.antlr4.parser.enabled", "true");

        // KieServices 가져오기
        KieServices kieServices = KieServices.Factory.get();

        // KieContainer 로드 (pom.xml에 kie-maven-plugin 설정 필요)
        KieContainer kContainer = kieServices.getKieClasspathContainer();

        // KieSession 생성
        KieSession kSession = kContainer.newKieSession("ksession-rules");

        // 계산 객체 생성 및 Working Memory에 삽입
        Calculation calculation = new Calculation();
        kSession.insert(calculation);

        // 룰 실행
        kSession.fireAllRules();

        // 결과 확인
        System.out.println("최종 계산 결과: " + calculation.getResult());

        // 세션 종료
        kSession.dispose();
    }
}
