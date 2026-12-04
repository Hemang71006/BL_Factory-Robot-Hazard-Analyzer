package factoryrobot;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Factory Robot Hazard Analyzer
 * Use Case     : UC8 - Fully Modular OOPS-Compliant
 * Author       : Hemang
 * Date         : 05-11-2026
 *
 * Description:
 * Automated tests for factory robot hazard analyzer.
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

    // Test heading displayed
    @Test
    void testHeadingDisplayed() {
        assertTrue(runMain("0.5\n10\nWorn\n").contains("FACTORY ROBOT HAZARD ANALYZER"));
    }

    // Test valid risk score
    @Test
    void testValidRiskScore() {
        assertTrue(runMain("0.5\n10\nWorn\n").contains("20.5"));
    }

    // Test invalid arm precision
    @Test
    void testInvalidArmPrecision() {
        assertTrue(runMain("2.0\n10\nWorn\n").contains("Error: Arm precision must be 0.0-1.0"));
    }

    // Test invalid worker density
    @Test
    void testInvalidWorkerDensity() {
        assertTrue(runMain("0.5\n30\nWorn\n").contains("Error: Worker density must be 1-20"));
    }

    // Test invalid machinery state
    @Test
    void testInvalidMachineryState() {
        assertTrue(runMain("0.5\n10\nNormal\n").contains("Error: Unsupported machinery state"));
    }

    // Test output not empty
    @Test
    void testOutputNotEmpty() {
        assertFalse(runMain("0.5\n10\nWorn\n").isEmpty());
    }
}
