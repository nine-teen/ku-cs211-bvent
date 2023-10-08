package cs211.project.models;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.time.LocalDateTime;

public class Message implements Identifiable<Message.MessangeId> {
    private final ObjectProperty<MessangeId> id  = new SimpleObjectProperty<>(this, "id");
    private final StringProperty text = new SimpleStringProperty(this,"text");
    
    public String getText() {
        return text.get();
    }
    
    public StringProperty textProperty() {
        return text;
    }
    public Message(String sender, String coteamId, LocalDateTime timeStamp,String text){
        MessangeId id = new MessangeId(sender, coteamId, timeStamp);
        this.id.set(id);
        this.text.set(text);
    }
    @Override
    public MessangeId getId() {
        return id.get();
    }
    public static class MessangeId {
        private final StringProperty sender = new SimpleStringProperty(this,"sender");
        private final StringProperty coteamId = new SimpleStringProperty(this,"coteamId");
        private final ObjectProperty<LocalDateTime> timeStamp = new SimpleObjectProperty<>(this,"timeStamp");
        
        public MessangeId(String sender, String coteamId, LocalDateTime timeStamp) {
            this.sender.set(sender);
            this.coteamId.set(coteamId);
            this.timeStamp.set(timeStamp);
        }
        @Override
        public boolean equals(Object o) {
            if(o instanceof MessangeId) {
                MessangeId obj = (MessangeId)o;
                return this.sender.get().equals(obj.sender.get()) &&
                        this.coteamId.get().equals(obj.coteamId.get()) &&
                        this.timeStamp.get().equals(obj.timeStamp.get());
            }
            
            return false;
        }
        public String getSender() {
            return sender.get();
        }
        
        public StringProperty senderProperty() {
            return sender;
        }
        
        public String getCoteamId() {
            return coteamId.get();
        }
        
        public StringProperty coteamIdProperty() {
            return coteamId;
        }
        
        public LocalDateTime getTimeStamp() {
            return timeStamp.get();
        }
        
        public ObjectProperty<LocalDateTime> timeStampProperty() {
            return timeStamp;
        }
    }

}
