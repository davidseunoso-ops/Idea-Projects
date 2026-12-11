import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ZonesTest {

    private StateVerification stateVerification;

    @BeforeEach
    public void setup() {
        stateVerification = new StateVerification();
    }

    @Test
    public void testThatWhenIGetAState_GeopoliticalZoneIsReturned() {
        String state = "Gombe";
        String geopoliticalZone = stateVerification.check(state);
        assertEquals("NORTHEAST", geopoliticalZone);
    }

    @Test
    public void testThatWhenIGetAnInvalidState_ErrorIsThrown() {
        String state = "Alabama";

        try {
            stateVerification.check(state);
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException me) {
            assertEquals("State Not Found", me.getMessage());
        }
    }
}
