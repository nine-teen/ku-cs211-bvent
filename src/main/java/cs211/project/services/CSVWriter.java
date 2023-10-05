package cs211.project.services;

import java.io.Writer;
import java.io.BufferedWriter;
import java.io.IOException;

import java.util.List;
import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class CSVWriter<S> extends BufferedWriter {
    private final ObservableList<CSVField<S, ?>> fields = FXCollections.observableList(new ArrayList<>());

    public CSVWriter(Writer out) {
        super(out);
    }

    public void write(S model) throws IOException {
        List<String> values = new ArrayList<>();

        fields.forEach(field -> writeHelper(model, values, field));

        write(String.join(",", values));
        newLine();
    }

    private <T> void writeHelper(S model, List<String> values, CSVField<S, T> field) {
        values.add(field.getConverter().toString(field.getValueFactory().call(new CSVField.ValueDataFeatures<>(model, field)).getValue()));
    }

    public ObservableList<CSVField<S, ?>> getFields() {
        return fields;
    }
}
