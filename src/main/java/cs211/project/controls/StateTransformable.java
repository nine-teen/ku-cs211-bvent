package cs211.project.controls;

public interface StateTransformable {
    enum State {
        DEFAULT(""),
        SUCCESS("success"),
        WARNING("warning"),
        DANGER("danger");

        private final String styleClass;

        State(String styleClass) {
            this.styleClass = styleClass;
        }

        public String getStyleClass() {
            return styleClass;
        }
    }

    void setState(State state);

    State getState();
}
