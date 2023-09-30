package cs211.project.models;

import javafx.beans.binding.StringExpression;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;


public class ActivityList {

    private ArrayList<Activity> activityList = new ArrayList<>();

    public Activity findById(String id){
        for(Activity activity:activityList){
            if(activity.isId(id)){
                return activity;
            }
        }
        return null;
    }


    public void addActivity(String id, String activityName, String description, String eventId, LocalDateTime start, LocalDateTime end){
        id = id.trim();
        activityName = activityName.trim();
        Activity activity = new Activity(id, activityName, description, eventId,start,end);

       if(activity.isId(id)) {
           activityList.add(activity);
       }
    }

    public void addActivity(Activity activity){
        if(findById(activity.getId()) == null){
            activityList.add(activity);
        }
    }

    public void addActivity(ArrayList<Activity> activityList){
        this.activityList.addAll(activityList);
    }



    public ArrayList<Activity> findByEventId(String eventId){
        ArrayList<Activity> target = new ArrayList<>();
        for(Activity activity:activityList){
            if(activity.getEventId().equals(eventId)){
                target.add(activity);
            }
        }
        if(target.isEmpty()){
            return null;
        }
        return target;
    }

    public void removeActivity(String id){
        if(findById(id) != null){
            activityList.remove(findById(id));
        }
    }

    public void removeActivity(Activity activity){
        if(findById(activity.getId()) != null){
            activityList.remove(activity);
        }
    }



    public int getSize(){
        return activityList.size();
    }


    public ArrayList<Activity> getActivityList() {
        return activityList;
    }
}
