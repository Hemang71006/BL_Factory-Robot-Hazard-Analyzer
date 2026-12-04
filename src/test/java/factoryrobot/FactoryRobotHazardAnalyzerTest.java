package factoryrobot;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Factory Robot Hazard Analyzer
 * Use Case     : UC4 - Introduce Conditional Validation
 * Author       : Hemang
 * Date         : 05-11-2026
 *
 * Description:
 * Automated tests for conditional input validation.
 */

class FactoryRobotHazardAnalyzerTest {

    private String runMain(String input) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        java.io.InputStream originalIn = System.in;
        System.setOut(new PrintStream(out));
        System.setIn(new ByteArrayInputStream(input.getBytes()));
        try {
            FactoryRobotHazardAnalyzer.main(new String[]{});
        } finally {
            System.setOut(originalOut);
            System.setIn(originalIn);
        }
        return out.toString();
    }

    @Test
    void testValidInputRiskScore() {
        assertTrue(runMain("0.5\n10\nWorn\n").contains("20.5"));
    }

    @Test
    void testInvalidArmPrecision() {
        assertTrue(runMain("2.0\n10\nWorn\n").contains("Error: Arm precision must be 0.0-1.0"));
    }

    @Test
    void testInvalidWorkerDensity() {
        assertTrue(runMain("0.5\n30\nWorn\n").contains("Error: Worker density must be 1-20"));
    }

    @Test
    void testInvalidMachineryState() {
        assertTrue(runMain("0.5\n10\nNormal\n").contains("Error: Unsupported machinery state"));
    }

    @Test
    void testHeadingDisplayed() {
        assertTrue(runMain("0.5\n10\nWorn\n").contains("FACTORY ROBOT HAZARD ANALYZER"));
    }

    @Test
    void testRiskScoreLabel() {
        assertTrue(runMain("0.5\n10\nWorn\n").contains("Robot Hazard Risk Score:"));
    }

    @Test
    void testOutputNotEmpty() {
        assertFalse(runMain("0.5\n10\nWorn\n").isEmpty());
    }
}
