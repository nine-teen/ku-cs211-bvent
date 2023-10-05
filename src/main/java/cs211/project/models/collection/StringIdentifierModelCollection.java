package cs211.project.models.collection;

import java.util.UUID;

import cs211.project.models.Identifiable;

public abstract class StringIdentifierModelCollection<E extends Identifiable<? extends String>> extends ModelCollection<String, E> {
    @Override
    public String generate() {
        return UUID.randomUUID().toString();
    }
}
