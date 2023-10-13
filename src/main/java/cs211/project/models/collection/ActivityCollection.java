package cs211.project.models.collection;

import java.time.LocalDate;
import java.time.LocalDateTime;

import java.util.*;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyObjectProperty;

import javafx.collections.ListChangeListener;

import cs211.project.models.Activity;
import cs211.project.models.Interval;

public class ActivityCollection extends StringIdentifierModelCollection<Activity> {
    private final ReadOnlyObjectWrapper<Interval<LocalDateTime>> time = new ReadOnlyObjectWrapper<>(this, "time", new Interval<>(LocalDateTime.MIN, LocalDateTime.MAX));

    {
        getModelUnmodifiable().addListener((ListChangeListener<? super Activity>) change -> time.set(new Interval<>(
                change.getList().stream().map(activity -> activity.getTime().getStart()).min(LocalDateTime::compareTo).orElse(LocalDateTime.MIN),
                change.getList().stream().map(activity -> activity.getTime().getEnd()).max(LocalDateTime::compareTo).orElse(LocalDateTime.MAX)
        )));
    }

    public Interval<LocalDateTime> getTime() {
        return time.get();
    }

    public ReadOnlyObjectProperty<Interval<LocalDateTime>> timeProperty() {
        return time.getReadOnlyProperty();
    }

    public List<List<Activity>> getActivitiesByStartDate() {
        List<Activity> sortedActivities = new ArrayList<>(getModelUnmodifiable());
        Collections.sort(sortedActivities);
        
        Map<LocalDate, List<Activity>> activitiesGroupedByStartDate = new TreeMap<>();
        
        for (Activity activity : sortedActivities) {
            LocalDate startDate = activity.getTime().getStart().toLocalDate();
            activitiesGroupedByStartDate
                    .computeIfAbsent(startDate, k -> new ArrayList<>())
                    .add(activity);
        }
        
        return new ArrayList<>(activitiesGroupedByStartDate.values());
    }
}
