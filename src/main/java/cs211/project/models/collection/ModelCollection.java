package cs211.project.models.collection;

import java.util.HashSet;
import java.util.Collection;
import java.util.function.Predicate;

import javafx.collections.ObservableSet;
import javafx.collections.FXCollections;

import cs211.project.models.Identifiable;

public abstract class ModelCollection<K, E extends Identifiable<? extends K>> {
    protected final ObservableSet<E> models = FXCollections.observableSet(new HashSet<>());

    public abstract K generate();

    public E find(K key) {
        for (E model : models)
            if (model.getId().equals(key))
                return model;

        return null;
    }

    public Collection<E> findAll(K key) {
        return models.stream().filter(model -> model.getId().equals(key)).toList();
    }

    public Collection<E> findAll(Predicate<E> predicate) {
        return models.stream().filter(predicate).toList();
    }

    public ObservableSet<E> getModels() {
        return models;
    }
}
