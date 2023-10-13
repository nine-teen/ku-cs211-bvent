package cs211.project.models;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyObjectProperty;

public class Interval<T> {
    private final ReadOnlyObjectWrapper<T> start = new ReadOnlyObjectWrapper<>(this, "start");
    private final ReadOnlyObjectWrapper<T> end = new ReadOnlyObjectWrapper<>(this, "end");

    public Interval(T start, T end) {
        this.start.set(start);
        this.end.set(end);
    }

    public T getStart() {
        return start.get();
    }

    public T getEnd() {
        return end.get();
    }

    public ReadOnlyObjectProperty<T> startProperty() {
        return start.getReadOnlyProperty();
    }

    public ReadOnlyObjectProperty<T> endProperty() {
        return end.getReadOnlyProperty();
    }

    @Override
    public String toString() {
        return getStart() + " - " + getEnd();
    }
}
