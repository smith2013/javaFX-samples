package com.tetra.drools;

import com.tetra.drools.model.Dictionary;

import com.tetra.drools.model.Sentence;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class FindWords {

    public static void main(String[] args) {
        // KieServices 인스턴스 생성
        KieServices ks = KieServices.Factory.get();
        // kmodule.xml 설정을 로드하여 KieContainer 생성
        KieContainer kc = ks.getKieClasspathContainer();
        // 룰 세션 생성
        KieSession kSession = kc.newKieSession("findwords-rules");

        try {
            // Fact 객체들을 Working Memory에 삽입
            // Rule 1을 테스트하기 위한 Fact
            Dictionary dictionary = new Dictionary("cat", "dog", "apple");
            kSession.insert(dictionary);
            
            Sentence sentence1 = new Sentence("The cat sat on the mat.");
            kSession.insert(sentence1);
            
            // Rule 2를 테스트하기 위한 Fact
            Sentence sentence2 = new Sentence("The dog is a good boy.");
            kSession.insert(sentence2);
            
            Sentence sentence3 = new Sentence("A car is a fast vehicle.");
            kSession.insert(sentence3);

            System.out.println("Drools 룰 실행을 시작합니다.");
            // 모든 룰 실행
            kSession.fireAllRules();
            System.out.println("Drools 룰 실행을 완료했습니다.");

        } finally {
            // 세션 자원 해제
            kSession.dispose();
        }
    }
}
