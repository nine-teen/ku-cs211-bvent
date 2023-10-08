package cs211.project.models.collection;

import cs211.project.models.UserEvent;

public class UserEventCollection extends ModelCollection<UserEvent.UserEventId, UserEvent> {
    @Override
    public UserEvent.UserEventId generate() {
        return null;
    }
}
