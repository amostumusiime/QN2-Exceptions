import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SmartMeterTest {

    @Test
    public void testLoadingTokenReopensClosedValve() {
        // Start with 0 balance, which forces the valve shut
        SmartMeter meter = new SmartMeter("KIS-001", 0.0);
        assertFalse(meter.isValveOpen(), "Valve should be closed initially with 0 balance.");

        // Load a fresh mobile money token
        meter.loadToken(5000.0); // Adds UGX 5000

        // Assert that the valve successfully flipped back to true (open)
        assertTrue(meter.isValveOpen(), "Loading a token must re-open a closed valve.");
        assertEquals(5000.0, meter.getCreditBalance(), 0.001);
    }

    @Test
    public void testConsumptionBeyondCreditClosesValve() {
        // Set up a meter with a small balance (UGX 100 allows exactly 2 litres)
        SmartMeter meter = new SmartMeter("KIS-002", 100.0);
        assertTrue(meter.isValveOpen());

        // Attempting to consume 3 litres requires UGX 150 (exceeds available balance)
        boolean status = meter.recordConsumption(3.0);

        // Assertions verifying safety system actions
        assertFalse(status, "Consumption request should be blocked/failed due to insufficient credit.");
        assertEquals(0.0, meter.getCreditBalance(), 0.001, "Balance should drain to exactly 0.");
        assertFalse(meter.isValveOpen(), "The automatic valve must drop closed when credit is exhausted.");
    }
}