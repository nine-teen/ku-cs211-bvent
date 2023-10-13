package cs211.project.models.collection;

import cs211.project.models.UserBlackList;

import java.util.UUID;

public class UserBlackListCollection extends ModelCollection<UserBlackList.UserBlackListId, UserBlackList> {
    @Override
    public UserBlackList.UserBlackListId generate() {
        return new UserBlackList.UserBlackListId(UUID.randomUUID().toString(), UUID.randomUUID().toString());
    }
}
