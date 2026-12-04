package factoryrobot;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Factory Robot Hazard Analyzer
 * Use Case     : UC6 - Custom Robot Safety Exception
 * Author       : Hemang
 * Date         : 05-11-2026
 *
 * Description:
 * Automated tests for custom robot safety exception.
 */

class FactoryRobotHazardAnalyzerTest {

    @Test
    void testValidInputsNoException() throws RobotSafetyException {
        FactoryRobotHazardAnalyzer.validateInputs(0.5, 10, "Worn");
    }

    @Test
    void testInvalidArmPrecisionThrows() {
        RobotSafetyException ex = assertThrows(RobotSafetyException.class, () -> FactoryRobotHazardAnalyzer.validateInputs(2.0, 10, "Worn"));
        assertEquals("Error: Arm precision must be 0.0-1.0", ex.getMessage());
    }

    @Test
    void testInvalidWorkerDensityThrows() {
        RobotSafetyException ex = assertThrows(RobotSafetyException.class, () -> FactoryRobotHazardAnalyzer.validateInputs(0.5, 0, "Worn"));
        assertEquals("Error: Worker density must be 1-20", ex.getMessage());
    }

    @Test
    void testInvalidMachineryStateThrows() {
        RobotSafetyException ex = assertThrows(RobotSafetyException.class, () -> FactoryRobotHazardAnalyzer.validateInputs(0.5, 10, "Normal"));
        assertEquals("Error: Unsupported machinery state", ex.getMessage());
    }

    @Test
    void testBoundaryValidLow() throws RobotSafetyException {
        FactoryRobotHazardAnalyzer.validateInputs(0.0, 1, "Critical");
    }

    @Test
    void testBoundaryValidHigh() throws RobotSafetyException {
        FactoryRobotHazardAnalyzer.validateInputs(1.0, 20, "Faulty");
    }

    @Test
    void testExceptionType() {
        assertThrows(NullPointerException.class, () -> FactoryRobotHazardAnalyzer.validateInputs(0.5, 10, null));
    }
}
