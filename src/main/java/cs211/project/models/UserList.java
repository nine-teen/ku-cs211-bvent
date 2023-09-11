package cs211.project.models;

import java.util.ArrayList;

public class UserList {

    private final ArrayList<User> users = new ArrayList<>();

    public User findUserByUsername(String username){
        for(User user:users){
            if(user.isUsername(username)){
                return user;
            }
        }
        return null;
    }

    public void addUser(String username, String password, String firstName, String lastName){
        User target = findUserByUsername(username);
        if(target == null){
            users.add(new User(username,password,firstName,password));
        }
    }

    public void addUser(User user){
        if(findUserByUsername(user.getUsername()) == null){
            users.add(user);
        }
    }

    public void addUser(ArrayList<User> userArrayList){
        users.addAll(userArrayList);
    }

    public void removeUser(String username){
        if(findUserByUsername(username) != null){
            users.remove(findUserByUsername(username));
        }
    }

    public void removeUser(User user){
        if(findUserByUsername(user.getUsername()) != null){
            users.remove(user);
        }
    }

    public User login(String username, String password){
        User target = findUserByUsername(username);
        if(target.validatePassword(password)){
            return target;
        }
        return null;
    }

    public int getSize(){
        return users.size();
    }

    public ArrayList<User> getUsers() {
        return users;
    }
}
