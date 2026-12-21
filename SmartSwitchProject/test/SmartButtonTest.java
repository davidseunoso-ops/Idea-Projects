import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SmartButtonTest {

    @Test
    public void testThatDevice_IsOffWhenCreated() {
        SmartButton smartButton = new SmartButton();

        Assertions.assertEquals(State.OFF, smartButton.getState());
    }

    @Test
    public void testThatTheFirstClickOfTheDevice_ChangesTheDeviceStateToAutoOff() {
        SmartButton smartButton = new SmartButton();

        smartButton.click();
        Assertions.assertEquals(State.AUTO_OFF, smartButton.getState());

    }

    @Test
    public void testThatTheSecondClickOfTheDevice_ChangesTheDeviceStateToOn() {
        SmartButton smartButton = new SmartButton();

        smartButton.click();
        smartButton.click();

        Assertions.assertEquals(State.ON, smartButton.getState());
    }

    @Test
    public void testThatTheThirdClickOfTheDevice_ChangesTheDeviceStateToAutoOn() {
        SmartButton smartButton = new SmartButton();

        smartButton.click();
        smartButton.click();
        smartButton.click();

        Assertions.assertEquals(State.AUTO_ON, smartButton.getState());
    }

    @Test
    public void testThatTheFourthClickOfTheDevice_ChangesTheDeviceStateOff() {
        SmartButton smartButton = new SmartButton();

        smartButton.click();
        smartButton.click();
        smartButton.click();
        smartButton.click();

        Assertions.assertEquals(State.OFF, smartButton.getState());
    }
}
