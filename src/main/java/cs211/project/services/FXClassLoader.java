package cs211.project.services;

import java.util.Set;

import org.reflections.Reflections;
import org.reflections.util.FilterBuilder;
import org.reflections.util.ConfigurationBuilder;

public class FXClassLoader<T> implements Loader<Class<? extends T>> {
    private final Class<T> superClass;

    public FXClassLoader(Class<T> superClass) {
        this.superClass = superClass;
    }

    @Override
    public Set<Class<? extends T>> load(String pkg) {
        Reflections reflections = new Reflections(
                new ConfigurationBuilder()
                        .forPackage(pkg)
                        .filterInputsBy(new FilterBuilder().includePackage(pkg))
        );

        return reflections.getSubTypesOf(superClass);
    }
}
