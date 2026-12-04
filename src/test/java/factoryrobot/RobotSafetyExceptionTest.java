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

class RobotSafetyExceptionTest {

    // Test exception message
    @Test
    void testExceptionMessage() {
        RobotSafetyException ex = new RobotSafetyException("Error: Arm precision must be 0.0-1.0");
        assertEquals("Error: Arm precision must be 0.0-1.0", ex.getMessage());
    }

    // Test exception is Exception
    @Test
    void testExceptionIsException() {
        assertTrue(new RobotSafetyException("msg") instanceof Exception);
    }

    // Test null message
    @Test
    void testNullMessage() {
        RobotSafetyException ex = new RobotSafetyException(null);
        assertNull(ex.getMessage());
    }

    // Test empty message
    @Test
    void testEmptyMessage() {
        RobotSafetyException ex = new RobotSafetyException("");
        assertEquals("", ex.getMessage());
    }

    // Test throw and catch
    @Test
    void testThrowAndCatch() {
        assertThrows(RobotSafetyException.class, () -> {
            throw new RobotSafetyException("boom");
        });
    }

    // Test cause is null
    @Test
    void testCauseIsNullByDefault() {
        RobotSafetyException ex = new RobotSafetyException("msg");
        assertNull(ex.getCause());
    }
}
