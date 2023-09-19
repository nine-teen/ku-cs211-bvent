package cs211.project.models;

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
    private int numMember;

    public CoTeam(String leaderName, String name, String id, String eventId, int maxMember) {
        this.leaderName = leaderName;
        this.name = name;
        this.id = id;
        this.eventId = eventId;
        this.maxMember = maxMember;
    }

    public CoTeam(String name, String id, String eventId, int maxMember) {
        this.name = name;
        this.id = id;
        this.eventId = eventId;
        this.maxMember = maxMember;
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

    public void updateStatus(){
        if(this.numMember >= maxMember){
            teamStatus = TeamStatus.FULL;
        }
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

    public int getNumMember() {
        return numMember;
    }

    public TeamStatus getTeamStatus() {
        return teamStatus;
    }



}
