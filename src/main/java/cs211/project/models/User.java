package cs211.project.models;

import java.time.LocalDateTime;

import java.util.Objects;

import javafx.beans.property.StringProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;

import at.favre.lib.crypto.bcrypt.BCrypt;

import cs211.project.cs211661project.Role;

public class User extends Person implements Identifiable<String> {
    private final StringProperty username = new SimpleStringProperty(this, "username");
    private final StringProperty password = new SimpleStringProperty(this, "password");

    private final ObjectProperty<Role> role = new SimpleObjectProperty<>(this, "role");
    private final ObjectProperty<LocalDateTime> lastLogon = new SimpleObjectProperty<>(this, "lastLogon");

    {
        setLastLogon(LocalDateTime.now());
    }

    public User() { }

    public User(String firstName, String lastName, String username, String password) {
        super(firstName, lastName);

        setUsername(username);
        setPassword(password);
        setRole(Role.AUTHOR);
    }

    public boolean verify(String password) {
        return BCrypt.verifyer().verify(password.toCharArray(), getPassword()).verified;
    }

    public void setUsername(String username) {
        this.username.set(username);
    }

    public void setPassword(String password) {
        this.password.set(BCrypt.withDefaults().hashToString(12, password.toCharArray()));
    }

    public void setRole(Role role) {
        this.role.set(role);
    }

    public void setLastLogon(LocalDateTime lastLogon) {
        this.lastLogon.set(lastLogon);
    }

    public String getUsername() {
        return username.get();
    }

    public String getPassword() {
        return password.get();
    }

    public Role getRole() {
        return role.get();
    }

    public LocalDateTime getLastLogon() {
        return lastLogon.get();
    }

    public StringProperty usernameProperty() {
        return username;
    }

    public StringProperty passwordProperty() {
        return password;
    }

    public ObjectProperty<Role> roleProperty() {
        return role;
    }

    public ObjectProperty<LocalDateTime> lastLogonProperty() {
        return lastLogon;
    }

    @Override
    public String getId() {
        return getUsername();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(username, user.username);
    }

    @Override
    public int hashCode() {
        return Objects.hash(username);
    }
}
