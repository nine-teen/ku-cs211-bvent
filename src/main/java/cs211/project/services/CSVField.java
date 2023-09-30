package cs211.project.services;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

import java.util.function.Consumer;

public class CSVField<S> {
    public record ValueDataFeatures<S>(String value, S target, CSVField<S> csvField, CSVReader<S> csvReader) { }

    private final ObjectProperty<Consumer<ValueDataFeatures<S>>> valueFactory = new SimpleObjectProperty<>();

    public void setValueFactory(Consumer<ValueDataFeatures<S>> valueFactory) {
        this.valueFactory.set(valueFactory);
    }

    public Consumer<ValueDataFeatures<S>> getValueFactory() {
        return valueFactory.get();
    }

    public ObjectProperty<Consumer<ValueDataFeatures<S>>> valueFactoryProperty() {
        return valueFactory;
    }
}
