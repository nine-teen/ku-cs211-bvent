package cs211.project.models;

import java.security.cert.CertPath;
import java.util.ArrayList;

public class CoTeamList {
    private final ArrayList<CoTeam> coTeams = new ArrayList<>();

    public CoTeam findById(String id){
        for(CoTeam coTeam: coTeams){
            if(coTeam.getId().equals(id)){
                return coTeam;
            }
        }
        return null;
    }

    public CoTeam findByName(String name){
        for(CoTeam coTeam: coTeams){
            if(coTeam.getName().equals(name)){
                return coTeam;
            }
        }
        return null;
    }

    public CoTeam findByLeader(String leaderName){
        for(CoTeam coTeam: coTeams){
            if(coTeam.getLeaderName().equals(leaderName)){
                return coTeam;
            }
        }
        return null;
    }

    public void addCoTeam(String leaderName, String name, String id, String eventId, int maxMember){
        leaderName = leaderName.trim();
        name = name.trim();
        id = id.trim();
        eventId = eventId.trim();
        if(findById(id) == null){
            coTeams.add(new CoTeam(leaderName, name, id, eventId, maxMember));
        }
    }


    public void addCoTeam(CoTeam coTeam){
        if(findById(coTeam.getId()) == null){
            coTeams.add(coTeam);
        }
    }

    public void addCoTeam(ArrayList<CoTeam> coTeams){
        this.coTeams.addAll(coTeams);
    }

    public void removeCoTeam(String id){
        CoTeam target = findById(id);
        if(target != null){
            coTeams.remove(target);
        }
    }

    public void removeCoTeam(CoTeam coTeam){
        if(findById(coTeam.getId()) != null){
            coTeams.remove(coTeam);
        }
    }

    public int getSize(){
        return coTeams.size();
    }

    public ArrayList<CoTeam> getCoTeams() {
        return coTeams;
    }
}
