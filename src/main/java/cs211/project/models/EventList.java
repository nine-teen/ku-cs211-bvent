package cs211.project.models;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class EventList {

    private final ArrayList<Event> events;

    public EventList(){
        events = new ArrayList<Event>();
    }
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

    public void addEvent(String id, String organizerName, String name, String description, String location, LocalDateTime start, LocalDateTime end, int maxMember){
        id = id.trim();
        organizerName = organizerName.trim();
        name = name.trim();
        description = description.trim();
        location = location.trim();
        name = name.trim();
        description = description.trim();
        if(findById(id) == null){
            Event event = new Event(id, organizerName,  name,  description,location, start,  end, maxMember);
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
