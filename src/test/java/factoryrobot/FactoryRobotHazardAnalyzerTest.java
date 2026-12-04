package factoryrobot;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Factory Robot Hazard Analyzer
 * Use Case     : UC1 - Display Static Hazard Message
 * Author       : Hemang
 * Date         : 05-11-2026
 *
 * Description:
 * Automated tests for static hazard message display.
 */

class FactoryRobotHazardAnalyzerTest {

    // Capture console output
    private String runMain() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(out));
        try {
            FactoryRobotHazardAnalyzer.main(new String[]{});
        } finally {
            System.setOut(original);
        }
        return out.toString();
    }

    // Test heading is displayed
    @Test
    void testHeadingDisplayed() {
        assertTrue(runMain().contains("FACTORY ROBOT HAZARD ANALYZER"));
    }

    // Test static message displayed
    @Test
    void testStaticMessageDisplayed() {
        assertTrue(runMain().contains("Robot Hazard Analysis System Initialized."));
    }

    // Test system ready message
    @Test
    void testSystemReadyMessage() {
        assertTrue(runMain().contains("System is ready to monitor factory robot safety."));
    }

    // Test monitored parameters displayed
    @Test
    void testMonitoredParametersDisplayed() {
        String output = runMain();
        assertTrue(output.contains("Monitoring Parameters:"));
        assertTrue(output.contains("Robot Arm Precision"));
    }

    // Test system status displayed
    @Test
    void testSystemStatusDisplayed() {
        assertTrue(runMain().contains("System Status: Ready"));
    }

    // Test output not empty
    @Test
    void testOutputNotEmpty() {
        assertFalse(runMain().isEmpty());
    }
}
