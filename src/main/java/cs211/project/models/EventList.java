package cs211.project.models;

import java.time.LocalDate;
import java.util.ArrayList;

public class EventList {

    private final ArrayList<Event> events = new ArrayList<>();


    public Event findById(String id){
        for (Event event:events){
            if(event.isId(id)){
                return event;
            }
        }
        return null;
    }

    public ArrayList<Event> findBySubName(String name){
        ArrayList<Event> target = new ArrayList<>();
        for(Event event:events){
            if(event.getName().contains(name)){
                target.add(event);
            }
        }
        if (target.isEmpty()){
            return null;
        }
        return target;
    }

    public void addEvent(String id, String name, String description, LocalDate start, LocalDate end){
        id = id.trim();
        name = name.trim();
        description = description.trim();
        Event event = findById(id);
        if(findById(id) == null){
            events.add(event);
        }
    }

    public void addEvent(Event event){
        if (findById(event.getId()) == null){
            events.add(event);
        }
    }

    public void addEvent(ArrayList<Event> eventArrayList){
        this.events.addAll(eventArrayList);
    }


    public ArrayList<Event> findByOrganizerName(String organizerName){
        ArrayList<Event> target = new ArrayList<>();
        for(Event event:this.events){
            if(event.getOrganizerName().equals(organizerName)){
                target.add(event);
            }
        }
        if(target.isEmpty()){
            return null;
        }
        return target;
    }

    public void removeEvent(String id){
        if(findById(id) != null){
            events.remove(findById(id));
        }
    }

    public void removeEvent(Event event){
        if(findById(event.getId()) != null){
            events.remove(event);
        }
    }

    public ArrayList<Event> getEvents() {
        return events;
    }
}
