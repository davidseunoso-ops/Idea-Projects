import java.util.Map;

public class SmartButton {

    private final Map<State, State> stateChange = Map.of(
        State.OFF, State.AUTO_OFF,
        State.AUTO_OFF, State.ON,
        State.ON, State.AUTO_ON,
        State.AUTO_ON, State.OFF
    );

    private State currentState = State.OFF;

    public State getState() {
        return currentState;
    }

    public void click() {
        currentState = stateChange.get(currentState);
    }
}
