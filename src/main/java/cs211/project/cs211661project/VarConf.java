package cs211.project.cs211661project;

import javafx.scene.text.Text;

public class VarConf {
    public enum Role { GUEST, USER, ADMIN }

    public final String NAME;
    public final Text LOGO;

    public Role role;

    public VarConf(String name, Text icon) {
        this.NAME = name;
        this.LOGO = icon;

        this.role = Role.GUEST;
    }
}
