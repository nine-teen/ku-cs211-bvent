package cs211.project.models.collection;

import java.time.LocalDateTime;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyObjectProperty;

import javafx.collections.SetChangeListener;

import cs211.project.models.Activity;
import cs211.project.models.Interval;

public class ActivityCollection extends StringIdentifierModelCollection<Activity> {
    private final ReadOnlyObjectWrapper<Interval<LocalDateTime>> time = new ReadOnlyObjectWrapper<>(this, "time");

    {
        models.addListener((SetChangeListener<Activity>) change -> {
            if (change.wasAdded())
                time.set(new Interval<>(
                        (getTime() == null || change.getElementAdded().getTime().getStart().isBefore(getTime().getStart())) ? change.getElementAdded().getTime().getStart() : getTime().getStart(),
                        (getTime() == null || change.getElementAdded().getTime().getEnd().isAfter(getTime().getEnd())) ? change.getElementAdded().getTime().getEnd() : getTime().getEnd()
                ));

            if (change.wasRemoved())
                time.set(new Interval<>(
                        change.getSet().stream().map(activity -> activity.getTime().getStart()).min(LocalDateTime::compareTo).orElse(LocalDateTime.MIN),
                        change.getSet().stream().map(activity -> activity.getTime().getEnd()).max(LocalDateTime::compareTo).orElse(LocalDateTime.MAX)
                ));
        });
    }

    public Interval<LocalDateTime> getTime() {
        return time.get();
    }

    public ReadOnlyObjectProperty<Interval<LocalDateTime>> timeProperty() {
        return time.getReadOnlyProperty();
    }
}
