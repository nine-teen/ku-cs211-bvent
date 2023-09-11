package cs211.project.models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Event {
    private final String id;
    private String name;
    private String description;
    private LocalDateTime start;
    private LocalDateTime end;
    private String organizerName;
    public enum EventStatus { COMING , IN_PROGRESS , ENDED}
    private EventStatus status = EventStatus.COMING;
    public enum NumMemberStatus  {NOT_FULL, FULL}
    private NumMemberStatus numMemberStatus =  NumMemberStatus.NOT_FULL;
    private int maxMember;
    private UserList members;
    private CoTeamList coTeams;
    private ActivityList activityList;




    public Event(String organizerName,String id, String name, String description, LocalDateTime start, LocalDateTime end, int maxMember) {
        this.organizerName = organizerName;
        this.id = id;
        this.name = name;
        this.description = description;
        this.start = start;
        this.end = end;
        this.maxMember = maxMember;

    }

    public void updateStatus(){
        LocalDateTime now = LocalDateTime.now();
        if(now.isBefore(start)){
            setStatus(EventStatus.COMING);
        }else if(now.isAfter(end)){
            setStatus(EventStatus.ENDED);
        }else{
            setStatus(EventStatus.IN_PROGRESS);
        }
    }

    public void updateNumMemberStatus(){
        if(members.getSize() >= maxMember){
            numMemberStatus = NumMemberStatus.FULL;
        }
    }


    public void addMember(User user){
        if(numMemberStatus == NumMemberStatus.NOT_FULL){
            members.addUser(user);
        }

    }

    public void removeMember(User user){
        if(members.getSize() != 0){
            members.removeUser(user);
        }

    }

    public void addCoTeam(CoTeam coTeam){
        coTeams.addCoTeam(coTeam);
    }

    public void removeCoTeam(CoTeam coTeam){
        if(coTeams.getSize() != 0){
            coTeams.removeCoTeam(coTeam);
        }
    }

    public boolean isId(String id){
        return this.id.equals(id);
    }

    public boolean isName(String name){
        return this.name.equals(name);
    }


    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getEnd() {
        return end;
    }

    public LocalDateTime getStart() {
        return start;
    }

    public String getOrganizerName() {
        return organizerName;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStart(LocalDateTime start) {
        this.start = start;
    }

    public void setEnd(LocalDateTime end) {
        this.end = end;
    }
    public void setOrganizerName(String organizerName) {
        this.organizerName = organizerName;
    }

    public void setMaxMember(int maxMember) {
        this.maxMember = maxMember;
    }

    public void setStatus(EventStatus status) {
        this.status = status;
    }

    public int getMaxMember() {
        return maxMember;
    }

    public CoTeamList getCoTeams() {
        return coTeams;
    }

    public UserList getMembers() {
        return members;
    }

    public EventStatus getStatus() {
        return status;
    }

    public ActivityList getActivityList() {
        return activityList;
    }

    public NumMemberStatus getNumMemberStatus() {
        return numMemberStatus;
    }
}
