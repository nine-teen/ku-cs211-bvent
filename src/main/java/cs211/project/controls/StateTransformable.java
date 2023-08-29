package cs211.project.controls;

public interface StateTransformable {
    enum State { DEFAULT, SUCCESS, WARNING, DANGER }

    void setState(State state);

    State getState();
}
