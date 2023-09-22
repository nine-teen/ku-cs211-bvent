package cs211.project.component;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

public class FXController extends FXComponent {
    private final ObjectProperty<Object> data = new SimpleObjectProperty<>();

    @Override
    public void initialize() { }

    public void setData(Object data) {
        this.data.set(data);
    }

    public Object getData() {
        return data.get();
    }

    public ObjectProperty<Object> dataProperty() {
        return data;
    }
}
