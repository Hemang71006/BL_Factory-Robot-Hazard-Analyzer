package factoryrobot;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Factory Robot Hazard Analyzer
 * Use Case     : UC3 - Calculate Hazard Risk Score
 * Author       : Hemang
 * Date         : 05-11-2026
 *
 * Description:
 * Automated tests for hazard risk score calculation.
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
    void testWornRiskScore() {
        assertTrue(runMain("0.5\n10\nWorn\n").contains("20.5"));
    }

    @Test
    void testFaultyRiskScore() {
        assertTrue(runMain("0.5\n10\nFaulty\n").contains("27.5"));
    }

    @Test
    void testCriticalRiskScore() {
        assertTrue(runMain("0.5\n10\nCritical\n").contains("37.5"));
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
