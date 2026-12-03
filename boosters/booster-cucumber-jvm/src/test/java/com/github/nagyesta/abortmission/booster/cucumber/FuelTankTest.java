package com.github.nagyesta.abortmission.booster.cucumber;

import com.github.nagyesta.abortmission.core.MissionControl;
import io.cucumber.junit.platform.engine.CucumberTestEngine;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.platform.testkit.engine.EngineTestKit;

import java.util.List;
import java.util.stream.IntStream;

import static com.github.nagyesta.abortmission.testkit.LaunchEvaluationUtil.*;
import static com.github.nagyesta.abortmission.testkit.vanilla.FuelTankTestAssets.*;
import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClasspathResource;

class FuelTankTest {

    private static final int FIRST_LINE_OF_EXAMPLES = 14;
    private static final int LAST_LINE_OF_EXAMPLES = 18;
    private static final String RESOURCE_PATH = "com/github/nagyesta/abortmission/booster/cucumber/fueltank/FuelTank.feature";
    private static final String RESOURCE = "classpath:" + RESOURCE_PATH;
    private static final List<String> EXPECTED_DISPLAY_NAMES = IntStream.rangeClosed(FIRST_LINE_OF_EXAMPLES, LAST_LINE_OF_EXAMPLES)
            .mapToObj(i -> "Fuel_1 Fuel tank should fill (" + RESOURCE + ":" + i + ")")
            .toList();

    @Test
    @Tag("integration")
    @SuppressWarnings("checkstyle:MagicNumber")
    void testAssumption() {
        EngineTestKit
                .engine(new CucumberTestEngine())
                .selectors(selectClasspathResource(RESOURCE_PATH))
                .configurationParameter(GLUE_PROPERTY_NAME, "com.github.nagyesta.abortmission.booster.cucumber.fueltank")
                .execute()
                .testEvents()
                .assertStatistics(stats -> stats
                        .skipped(DISABLED_CASES)
                        .started(TOTAL_CASES)
                        .succeeded(SUCCESSFUL_CASES)
                        .aborted(ABORTED_CASES)
                        .failed(FAILED_CASES));
        MissionControl.commandOps(CONTEXT_NAME).allEvaluators()
                .forEach(evaluator -> {
                    assertEquals(FUEL_TANK_NOMINAL_STATS.getReadOnlyMission().getSnapshot(),
                            evaluator.getStats().getReadOnlyMission().getSnapshot());
                    //check display names
                    assertIterableEquals(EXPECTED_DISPLAY_NAMES, findCountdownDisplayNamesForMeasurementsOf(evaluator));
                    assertIterableEquals(EXPECTED_DISPLAY_NAMES, findMissionDisplayNamesForMeasurementsOf(evaluator));
                    //check exception details
                    assertIterableEquals(EXPECTED_EXCEPTIONS, findExceptionsForMissionFailuresOf(evaluator));
                    assertIterableEquals(EXPECTED_MESSAGES, findThrowableMessagesForMissionFailuresOf(evaluator));
                    forEachNonFilteredStackTraceElementOfMissionFailures(evaluator,
                            e -> Assertions.assertTrue(e.startsWith("com.github.nagyesta"), "Unexpected stack trace: " + e));
                });
    }

}
