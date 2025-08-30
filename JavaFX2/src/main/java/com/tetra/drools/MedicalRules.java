package com.tetra.drools;

import com.tetra.drools.model.*;

import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class MedicalRules {
    public static void main(String[] args) {
        KieServices ks = KieServices.Factory.get();
        KieContainer kc = ks.getKieClasspathContainer();
        KieSession kSession = kc.newKieSession("medical-session2");

        try {
            // 환자 정보와 진단 객체 생성 및 삽입
            Patient patient = new Patient("김철수", 50);
            Diagnosis diagnosis = new Diagnosis();
            kSession.insert(patient);
            kSession.insert(diagnosis);
            
            // 검사 결과 데이터 생성 및 삽입
            TestResult liverTest = new TestResult("Liver Function Test", 120.0, false);
            TestResult cancerTest = new TestResult("Cancer Marker Test", 180.0, false);
            TestResult diabetesTest = new TestResult("Diabetes Test", 115.0, false);
            
            kSession.insert(liverTest);
            kSession.insert(cancerTest);
            kSession.insert(diabetesTest);

            System.out.println("의료 진단 룰 실행 시작...");
            // 룰 실행
            kSession.fireAllRules();
            
            System.out.println("\n===== 최종 진단 보고서 =====");
            System.out.println("환자: " + patient.getName());
            System.out.println("진단명: " + diagnosis.getDisease());
            System.out.println("권고 사항: " + diagnosis.getRecommendation());

        } finally {
            kSession.dispose();
        }
    }
}