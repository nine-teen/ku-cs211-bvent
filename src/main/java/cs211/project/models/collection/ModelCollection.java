package cs211.project.models.collection;

import java.util.ArrayList;
import java.util.Collection;
import java.util.function.Predicate;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import cs211.project.models.Identifiable;

public abstract class ModelCollection<K, E extends Identifiable<? extends K>> {
    private final ObservableList<E> models = FXCollections.observableList(new ArrayList<>());

    public abstract K generate();

    public final void add(E model) {
        if (find(model.getId()) == null)
            models.add(model);
    }

    public final void addAll(Collection<E> models) {
        models.forEach(this::add);
    }

    public final E find(K key) {
        if (key != null)
            for (E model : models)
                if (model.getId().equals(key))
                    return model;

        return null;
    }

    public final Collection<E> findAll(Predicate<E> predicate) {
        return models.stream().filter(predicate).toList();
    }

    public final void remove(K key) {
        remove(find(key));
    }

    public final void remove(E model) {
        if (model != null)
            models.remove(model);
    }

    public final void clear() {
        models.clear();
    }

    public final ObservableList<E> getModelUnmodifiable() {
        return FXCollections.unmodifiableObservableList(models);
    }
}
