package com.tetra.drools;

import org.drools.template.DataProviderCompiler;
import org.drools.template.DataProvider;
import org.drools.template.parser.DefaultTemplateContainer;
import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.KieModule;
import org.kie.api.builder.ReleaseId;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class DataDrivenRuleTemplate2 {
    public static void main(String[] args) throws IOException {
        String templatePath = "path/to/your/template.csv";
        String drlPath = "path/to/your/generated.drl";

        // Load the template file
        byte[] templateBytes = Files.readAllBytes(Paths.get(templatePath));

        // Create a DataProvider object and set the template data
        DataProvider dataProvider = new DataProvider();
        dataProvider.setData(templateBytes);

        // Compile the template using the DataProvider object
        DataProviderCompiler.compile(dataProvider, drlPath);

        // Load the generated DRL file
        byte[] drlBytes = Files.readAllBytes(Paths.get(drlPath));

        // Create KieServices and KieFileSystem
        KieServices kieServices = KieServices.Factory.get();
        KieFileSystem kieFileSystem = kieServices.newKieFileSystem();
        kieFileSystem.write(drlPath, kieServices.getResources().newByteArrayResource(drlBytes));

        // Build and deploy the KieModule
        KieBuilder kieBuilder = kieServices.newKieBuilder(kieFileSystem);
        kieBuilder.buildAll();
        KieModule kieModule = kieBuilder.getKieModule();

        // Create KieContainer and KieSession
        KieContainer kieContainer = kieServices.newKieContainer(kieModule.getReleaseId());
        KieSession kieSession = kieContainer.newKieSession();

        // Insert facts and fire rules
        Calculation calculation = new Calculation(1, "10 + 20");
        kieSession.insert(calculation);
        kieSession.fireAllRules();

        // Clean up
        kieSession.dispose();
    }
}}