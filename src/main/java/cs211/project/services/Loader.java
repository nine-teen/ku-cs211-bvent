package cs211.project.services;

import java.util.Collection;

@FunctionalInterface
public interface Loader<T> {
    Collection<T> load(String path);
}
