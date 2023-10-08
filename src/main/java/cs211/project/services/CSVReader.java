package cs211.project.services;

import java.io.Reader;
import java.io.BufferedReader;
import java.io.IOException;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Supplier;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import cs211.project.models.Identifiable;
import cs211.project.models.collection.ModelCollection;

public class CSVReader<S extends Identifiable<?>> extends BufferedReader {
    private final ObservableList<CSVField<S, ?>> fields = FXCollections.observableList(new ArrayList<>());

    public CSVReader(Reader in) {
        super(in);
    }

    public boolean exportNext(S model) throws IOException {
        String record = readLine();

        if (record == null)
            return false;

        Iterator<String> iterator = Arrays.stream(record.split(",")).iterator();

        for (CSVField<S, ?> field : fields) {
            if (iterator.hasNext())
                exportNextHelper(iterator.next().trim(), model, field);
            else
                break;
        }

        return true;
    }

    private <T> void exportNextHelper(String value, S model, CSVField<S, T> field) {
        field.getValueFactory().call(new CSVField.ValueDataFeatures<>(model, field)).setValue(field.getConverter().fromString(value));
    }

    public void exportAll(Supplier<S> supplier, ModelCollection<?, S> collection) throws IOException {
        for (S model = supplier.get(); exportNext(model); model = supplier.get()) {
            collection.add(model);
        }
    }

    public ObservableList<CSVField<S, ?>> getFields() {
        return fields;
    }
}
