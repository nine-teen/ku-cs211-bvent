package cs211.project.services;

import javafx.beans.property.Property;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

import javafx.util.Callback;
import javafx.util.StringConverter;

public class CSVField<S, T> {
    public record ValueDataFeatures<S, T>(S model, CSVField<S, T> csvField) { }

    public final StringConverter<T> DEFAULT_CONVERTER = new StringConverter<T>() {
        @Override
        public String toString(T t) {
            return t.toString();
        }

        @Override
        public T fromString(String s) {
            return null;
        }
    };
    public final Callback<ValueDataFeatures<S, T>, Property<T>> DEFAULT_VALUE_FACTORY = valueDataFeatures -> null;

    private final ObjectProperty<StringConverter<T>> converter = new SimpleObjectProperty<>(this, "converter", DEFAULT_CONVERTER);
    private final ObjectProperty<Callback<ValueDataFeatures<S, T>, Property<T>>> valueFactory = new SimpleObjectProperty<>(this, "valueFactory", DEFAULT_VALUE_FACTORY);

    public void setConverter(StringConverter<T> converter) {
        this.converter.set(converter);
    }

    public void setValueFactory(Callback<ValueDataFeatures<S, T>, Property<T>> valueFactory) {
        this.valueFactory.set(valueFactory);
    }

    public StringConverter<T> getConverter() {
        return converter.get();
    }

    public Callback<ValueDataFeatures<S, T>, Property<T>> getValueFactory() {
        return valueFactory.get();
    }

    public ObjectProperty<StringConverter<T>> converterProperty() {
        return converter;
    }

    public ObjectProperty<Callback<ValueDataFeatures<S, T>, Property<T>>> valueFactoryProperty() {
        return valueFactory;
    }
}
