package cs211.project.models;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class CoTeam {
    private String leaderName;
    private String name;
    private final String id;
    private final String eventId;
    private UserList coTeamUser = new UserList();
    public enum TeamStatus  {NOT_FULL, FULL}
    private TeamStatus teamStatus = TeamStatus.NOT_FULL;
    private int maxMember;
    LocalDateTime startDateTime;
    LocalDateTime endDateTime;

    public CoTeam(String name, String id, String eventId,LocalDateTime startDateTime, LocalDateTime endDateTime, int maxMember) {
        this.name = name;
        this.id = id;
        this.eventId = eventId;
        this.maxMember = maxMember;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
    }

    public CoTeam(String name, String id, String eventId, int maxMember) {
        this.name = name;
        this.id = id;
        this.eventId = eventId;
        this.maxMember = maxMember;
    }

    public void updateStatus(){
        if(this.coTeamUser.getSize() >= maxMember){
            teamStatus = TeamStatus.FULL;
        }
    }

    public void setName(String name) {
        this.name = name;
    }


    public void setLeaderName(String leaderName) {
        this.leaderName = leaderName;
    }

    public void setMaxMember(int maxMember) {
        this.maxMember = maxMember;
    }



    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public UserList getCoTeamUser() {
        return coTeamUser;
    }

    public String getEventId() {
        return eventId;
    }

    public String getLeaderName() {
        return leaderName;
    }

    public int getMaxMember() {
        return maxMember;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public TeamStatus getTeamStatus() {
        return teamStatus;
    }



}
