package cs211.project.models.collection;

import cs211.project.models.User;

public class UserCollection extends StringIdentifierModelCollection<User> {
    public User login(String username, String password) {
        User user = find(username);

        return user != null && user.verify(password) ? user : null;
    }
}
