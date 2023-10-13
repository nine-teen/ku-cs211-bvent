package cs211.project.models.collection;

import cs211.project.models.UserEvent;

import java.util.UUID;

public class UserEventCollection extends ModelCollection<UserEvent.UserEventId, UserEvent> {
    @Override
    public UserEvent.UserEventId generate() {
        return new UserEvent.UserEventId(UUID.randomUUID().toString(), UUID.randomUUID().toString());
    }
}
