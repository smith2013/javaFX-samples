package com.tetra.drools;


import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import com.tetra.drools.model.ArithmeticFact;

public class DroolsArithmeticExample_ {
    public static void main(String[] args) {
        try {
            // KieServices 인스턴스 가져오기
            KieServices ks = KieServices.Factory.get();
            KieContainer kContainer = ks.getKieClasspathContainer();
            KieSession kSession = kContainer.newKieSession("ArithmeticKSession");

            // 사칙 연산 테스트를 위한 Fact 객체 생성 및 삽입
            ArithmeticFact addition = new ArithmeticFact(10, 5, "+");
            ArithmeticFact subtraction = new ArithmeticFact(10, 5, "-");
            ArithmeticFact multiplication = new ArithmeticFact(10, 5, "*");
            ArithmeticFact division = new ArithmeticFact(10, 5, "/");
            ArithmeticFact divisionByZero = new ArithmeticFact(10, 0, "/");

            // Fact를 세션에 삽입
            kSession.insert(addition);
            kSession.insert(subtraction);
            kSession.insert(multiplication);
            kSession.insert(division);
            kSession.insert(divisionByZero);

            // 규칙 실행
            kSession.fireAllRules();

            // 세션 종료
            kSession.dispose();

        } catch (Throwable t) {
            t.printStackTrace();
        }
    }
}