package com.github.nagyesta.abortmission.booster.cucumber.fueltank;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.context.annotation.Configuration;

@CucumberContextConfiguration
//@Suite
//@IncludeEngines("cucumber")
//@SelectClasspathResource("com/github/nagyesta/abortmission/booster/cucumber/fueltank/FuelTank.feature")
public class FuelTankTestContext {

    @Configuration
    static class NoOpConfig {
    }
}
