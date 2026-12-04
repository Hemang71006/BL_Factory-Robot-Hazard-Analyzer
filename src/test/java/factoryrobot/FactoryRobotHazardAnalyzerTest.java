package factoryrobot;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Factory Robot Hazard Analyzer
 * Use Case     : UC2 - Accept Robot Hazard Inputs
 * Author       : Hemang
 * Date         : 05-11-2026
 *
 * Description:
 * Automated tests for robot hazard input acceptance.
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
    void testHeadingDisplayed() {
        assertTrue(runMain("0.5\n10\nWorn\n").contains("FACTORY ROBOT HAZARD ANALYZER"));
    }

    @Test
    void testInitializationMessage() {
        assertTrue(runMain("0.5\n10\nWorn\n").contains("Robot Hazard Analysis System Initialized."));
    }

    @Test
    void testArmPrecisionAccepted() {
        assertTrue(runMain("0.5\n10\nWorn\n").contains("Robot Arm Precision: 0.5"));
    }

    @Test
    void testWorkerDensityAccepted() {
        assertTrue(runMain("0.5\n10\nWorn\n").contains("Worker Density: 10"));
    }

    @Test
    void testMachineryStateAccepted() {
        assertTrue(runMain("0.5\n10\nWorn\n").contains("Machinery State: Worn"));
    }

    @Test
    void testInputDetailsSection() {
        assertTrue(runMain("0.5\n10\nWorn\n").contains("INPUT DETAILS"));
    }

    @Test
    void testOutputNotEmpty() {
        assertFalse(runMain("0.5\n10\nWorn\n").isEmpty());
    }
}
