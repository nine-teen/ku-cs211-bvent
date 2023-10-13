package cs211.project.models.collection;

import java.util.UUID;

import cs211.project.models.StringIdentifiable;

public abstract class StringIdentifierModelCollection<E extends StringIdentifiable> extends ModelCollection<String, E> {
    @Override
    public String generate() {
        return UUID.randomUUID().toString();
    }
}
