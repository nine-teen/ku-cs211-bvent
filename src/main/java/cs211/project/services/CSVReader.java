package cs211.project.services;

import java.io.*;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Supplier;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import cs211.project.models.Identifiable;
import cs211.project.models.collection.ModelCollection;

public class CSVReader<S extends Identifiable<?>> {
    private final BufferedReader reader;
    private final ObservableList<CSVField<S, ?>> fields = FXCollections.observableList(new ArrayList<>());

    public CSVReader(String path) throws IOException {
        File file = new File(path);

        file.getParentFile().mkdirs();
        file.createNewFile();

        reader = new BufferedReader(new FileReader(file));
    }

    public boolean exportNext(S model) throws IOException {
        String record = reader.readLine();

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

    public void close() throws IOException {
        reader.close();
    }

    public ObservableList<CSVField<S, ?>> getFields() {
        return fields;
    }
}
