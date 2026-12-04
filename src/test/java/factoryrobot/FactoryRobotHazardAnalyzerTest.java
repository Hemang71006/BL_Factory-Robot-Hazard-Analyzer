package factoryrobot;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Factory Robot Hazard Analyzer
 * Use Case     : UC5 - Refactor Validation Method
 * Author       : Hemang
 * Date         : 05-11-2026
 *
 * Description:
 * Automated tests for refactored validation method.
 */

class FactoryRobotHazardAnalyzerTest {

    @Test
    void testValidInputs() {
        assertTrue(FactoryRobotHazardAnalyzer.validateInputs(0.5, 10, "Worn"));
    }

    @Test
    void testInvalidArmPrecision() {
        assertFalse(FactoryRobotHazardAnalyzer.validateInputs(2.0, 10, "Worn"));
    }

    @Test
    void testInvalidWorkerDensity() {
        assertFalse(FactoryRobotHazardAnalyzer.validateInputs(0.5, 0, "Worn"));
    }

    @Test
    void testInvalidMachineryState() {
        assertFalse(FactoryRobotHazardAnalyzer.validateInputs(0.5, 10, "Normal"));
    }

    @Test
    void testBoundaryArmPrecisionLow() {
        assertTrue(FactoryRobotHazardAnalyzer.validateInputs(0.0, 10, "Worn"));
    }

    @Test
    void testBoundaryWorkerDensityHigh() {
        assertTrue(FactoryRobotHazardAnalyzer.validateInputs(0.5, 20, "Worn"));
    }

    @Test
    void testNullMachineryState() {
        assertThrows(NullPointerException.class, () -> FactoryRobotHazardAnalyzer.validateInputs(0.5, 10, null));
    }
}
