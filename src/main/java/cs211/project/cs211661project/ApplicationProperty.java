package cs211.project.cs211661project;

import javafx.scene.text.Text;
import javafx.beans.property.*;

import de.jensd.fx.glyphs.GlyphsDude;
import de.jensd.fx.glyphs.fontawesome.FontAwesomeIcon;

public class ApplicationProperty {
    private final StringProperty name = new SimpleStringProperty(this, "name", "BVent");
    private final ObjectProperty<Text> icon = new SimpleObjectProperty<>(this, "icon", GlyphsDude.createIcon(FontAwesomeIcon.NAVICON));

    private static final ApplicationProperty property = new ApplicationProperty();

    private ApplicationProperty() { }

    public String getName() {
        return name.get();
    }

    public Text getIcon() {
        return icon.get();
    }

    public ReadOnlyStringProperty nameProperty() {
        return name;
    }

    public ReadOnlyObjectProperty<Text> iconProperty() {
        return icon;
    }

    public static ApplicationProperty getProperty() {
        return property;
    }
}
