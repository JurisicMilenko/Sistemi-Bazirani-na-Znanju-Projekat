package com.example.sbnz.drools;

import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.KieModule;
import org.kie.api.runtime.KieContainer;
import org.kie.internal.io.ResourceFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
//@ComponentScan("com.example.sbnz.drools")
public class KlijentRulesConfiguration {
    private static final String drlFile = "rules/rules.drl";
    private static final String losiFile = "rules/losiKorisnici.drl";
    private static final String stariKlFile = "rules/preporukaStariKorisnici.drl";
    private static final String noviKlFile = "rules/preporukaNovi.drl";

    @Bean
    public KieContainer kieContainer() {
        KieServices kieServices = KieServices.Factory.get();

        KieFileSystem kieFileSystem = kieServices.newKieFileSystem();
        
        kieFileSystem.write(ResourceFactory.newClassPathResource(drlFile));
        kieFileSystem.write(ResourceFactory.newClassPathResource(losiFile));
        kieFileSystem.write(ResourceFactory.newClassPathResource(stariKlFile));
        kieFileSystem.write(ResourceFactory.newClassPathResource(noviKlFile));
        

        KieBuilder kieBuilder = kieServices.newKieBuilder(kieFileSystem);
        kieBuilder.buildAll();
        KieModule kieModule = kieBuilder.getKieModule();

        return kieServices.newKieContainer(kieModule.getReleaseId());
    }

}
