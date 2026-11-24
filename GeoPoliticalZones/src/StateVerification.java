public class StateVerification {

    public String check(String state) {
        validateInput(state);

        String formattedState = state.trim();

        for (GeoPoliticalZones zone : GeoPoliticalZones.values()) {
            if (isStateInZone(zone, formattedState)) {
                return zone.name();
            }
        }
        throw new IllegalArgumentException("State Not Found");
    }

    private void validateInput(String state) {
        if (state.trim().isEmpty()) {
            throw new IllegalArgumentException("State cannot be empty");
        }
    }

    private boolean isStateInZone(GeoPoliticalZones zone, String targetState) {
        for (String currentState : zone.getStates()) {
            if (currentState.equalsIgnoreCase(targetState)) {
                return true;
            }
        }
        return false;
    }
}
