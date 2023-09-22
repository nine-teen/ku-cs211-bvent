package cs211.project.models;

import cs211.project.cs211661project.VarConf;

import java.time.LocalDateTime;
import java.util.ArrayList;


public class User {

    private final String username;
    private String firstName;
    private String lastName;
    private String password;
    private final VarConf.Role role;
    private boolean status = true;
    private LocalDateTime latestLogin = LocalDateTime.now();
    private CoTeamList coTeamList;

    public User(String username, String password ,String firstName, String lastName){
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.role = VarConf.Role.USER;
    }

    public boolean isUsername(String username){
        return  this.username.equals(username);
    }

    public boolean validatePassword(String password){
        return this.password.equals(password);
    }

    public String getUsername() {
        return username;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public boolean getStatus() {
        return status;
    }

    public VarConf.Role getRole() {
        return role;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public void setTime(LocalDateTime latestLogin) {
        this.latestLogin = latestLogin;
    }

    public CoTeamList getCoTeamList() {
        return coTeamList;
    }

    public LocalDateTime getLatestLogin() {
        return latestLogin;
    }
}
