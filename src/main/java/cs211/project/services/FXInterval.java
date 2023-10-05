package cs211.project.services;

public class FXInterval<T> {
    private final T start;
    private final T end;

    public FXInterval(T start, T end) {
        this.start = start;
        this.end = end;
    }

    public T getStart() {
        return start;
    }

    public T getEnd() {
        return end;
    }
}
