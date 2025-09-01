package com.tetra.drools;

import org.drools.template.DataProvider;
import org.drools.template.DataProviderCompiler;
import org.drools.template.objects.ArrayDataProvider;
import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import com.tetra.drools.model.Calculation;

import java.io.*;
// ...

public class DataDrivenRuleTemplate {
// 예시 데이터 (계산식과 ID를 포함)
	public static void main(String [] args) {
		String[][] data = new String[][] {
		    new String[] { "Rule1", "1", "20 * 40 + ( 30 - 5 ) / 30" },
		    new String[] { "Rule2", "2", "100 + ( 50 * 2 )" }
		};
		
		DataProvider dataProvider = new ArrayDataProvider(data);
		DataProviderCompiler converter = new DataProviderCompiler();
		
		ClassLoader classLoader = DataDrivenRuleTemplate.class.getClassLoader();
		System.out.println(classLoader.toString());
		// Get the resource as an InputStream
//		InputStream templateStream = DataDrivenRuleTemplate.class.getResourceAsStream("com/tetra/drools/rules/rules-template.drt");
		InputStream templateStream=null;
		try {
		    String filePath = "src/main/resources/com/tetra/drools/rules/rules-template.drt";
		    templateStream = new FileInputStream(filePath);
		} catch (FileNotFoundException e) {
		    e.printStackTrace();
		}
		if (templateStream == null) {
		    throw new IllegalArgumentException("DRL template file not found on classpath!");
		}
		String drl = converter.compile(dataProvider, templateStream);
	
		
		// 동적으로 생성된 DRL 문자열을 KieSession에 로드
		KieServices ks = KieServices.Factory.get();
		KieFileSystem kfs = ks.newKieFileSystem();
		kfs.write("com/tetra/drools/rules/rules.drl", ks.getResources().newByteArrayResource(drl.getBytes()));
		
		KieBuilder kb = ks.newKieBuilder(kfs).buildAll();
		KieContainer kc = ks.newKieContainer(ks.getRepository().getDefaultReleaseId());
		KieSession kSession = kc.newKieSession();
		
		// 이제 동적으로 생성된 룰을 실행할 수 있습니다.
		Calculation calc1 = new Calculation();
		calc1.setId("1");
		kSession.insert(calc1);
		
		Calculation calc2 = new Calculation();
		calc2.setId("2");
		kSession.insert(calc2);
		
		kSession.fireAllRules();
	}
		
}