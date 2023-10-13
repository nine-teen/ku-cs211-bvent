package cs211.project.models.collection;

import cs211.project.models.UserCoTeam;

import java.util.UUID;

public class UserCoTeamCollection extends ModelCollection<UserCoTeam.UserCoTeamId, UserCoTeam> {
    @Override
    public UserCoTeam.UserCoTeamId generate() {
        return new UserCoTeam.UserCoTeamId(UUID.randomUUID().toString(), UUID.randomUUID().toString());
    }
}
