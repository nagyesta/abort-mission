package com.github.nagyesta.abortmission.booster.cucumber.parachute;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.context.annotation.Configuration;

@CucumberContextConfiguration
//@Suite
//@IncludeEngines("cucumber")
//@SelectClasspathResource("com/github/nagyesta/abortmission/booster/cucumber/parachute/ParachuteDrop.feature")
//@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.github.nagyesta.abortmission.booster.cucumber.parachute")
public class ParachuteTestContext {

    @Configuration
    static class NoOpConfig {
    }
}
