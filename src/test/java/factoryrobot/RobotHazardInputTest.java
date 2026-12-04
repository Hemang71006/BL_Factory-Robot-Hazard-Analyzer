package factoryrobot;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Project Name : Factory Robot Hazard Analyzer
 * Use Case     : UC8 - Fully Modular OOPS-Compliant
 * Author       : Hemang
 * Date         : 05-11-2026
 *
 * Description:
 * Automated tests for robot hazard input.
 */

class RobotHazardInputTest {

    // Test arm precision getter
    @Test
    void testArmPrecision() {
        RobotHazardInput input = new RobotHazardInput(0.5, 10, "Worn");
        assertEquals(0.5, input.getArmPrecision(), 0.0001);
    }

    // Test worker density getter
    @Test
    void testWorkerDensity() {
        RobotHazardInput input = new RobotHazardInput(0.5, 10, "Worn");
        assertEquals(10, input.getWorkerDensity());
    }

    // Test machinery state getter
    @Test
    void testMachineryState() {
        RobotHazardInput input = new RobotHazardInput(0.5, 10, "Worn");
        assertEquals("Worn", input.getMachineryState());
    }

    // Test boundary arm precision
    @Test
    void testBoundaryArmPrecision() {
        RobotHazardInput input = new RobotHazardInput(1.0, 20, "Critical");
        assertEquals(1.0, input.getArmPrecision(), 0.0001);
    }

    // Test null machinery state stored
    @Test
    void testNullMachineryState() {
        RobotHazardInput input = new RobotHazardInput(0.5, 10, null);
        assertNull(input.getMachineryState());
    }

    // Test zero worker density stored
    @Test
    void testZeroWorkerDensity() {
        RobotHazardInput input = new RobotHazardInput(0.5, 0, "Worn");
        assertEquals(0, input.getWorkerDensity());
    }
}
