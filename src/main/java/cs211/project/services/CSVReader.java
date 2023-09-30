package cs211.project.services;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.Reader;
import java.io.BufferedReader;
import java.io.IOException;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Iterator;

public class CSVReader<S> extends BufferedReader {
    private final ObservableList<CSVField<S>> fields = FXCollections.observableList(new ArrayList<>());

    public CSVReader(Reader in) {
        super(in);
    }

    public boolean exportNext(S target) throws IOException {
        String record = readLine();

        if (record == null)
            return false;

        Iterator<String> iterator = Arrays.stream(record.split(",")).iterator();

        for (CSVField<S> field : fields) {
            if (iterator.hasNext())
                field.getValueFactory().accept(new CSVField.ValueDataFeatures<>(iterator.next().trim(), target, field, this));
            else
                break;
        }

        return true;
    }

    public ObservableList<CSVField<S>> getFields() {
        return fields;
    }
}
