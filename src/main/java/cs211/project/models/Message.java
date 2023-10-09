package cs211.project.models;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.time.LocalDateTime;

public class Message implements Identifiable<Message.MessageId> {
    private final ObjectProperty<MessageId> id  = new SimpleObjectProperty<>(this, "id");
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
    public MessageId getId() {
        return id.get();
    }
    public static class MessageId {
        private final StringProperty sender = new SimpleStringProperty(this,"sender");
        private final StringProperty coTeamId = new SimpleStringProperty(this,"coteamId");
        private final ObjectProperty<LocalDateTime> timeStamp = new SimpleObjectProperty<>(this,"timeStamp");
        
        public MessageId(String sender, String coTeamId, LocalDateTime timeStamp) {
            this.sender.set(sender);
            this.coTeamId.set(coTeamId);
            this.timeStamp.set(timeStamp);
        }
        @Override
        public boolean equals(Object o) {
            if(o instanceof MessageId) {
                MessageId obj = (MessageId)o;
                return this.sender.get().equals(obj.sender.get()) &&
                        this.coTeamId.get().equals(obj.coTeamId.get()) &&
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
        
        public String getCoTeamId() {
            return coTeamId.get();
        }
        
        public StringProperty coTeamIdProperty() {
            return coTeamId;
        }
        
        public LocalDateTime getTimeStamp() {
            return timeStamp.get();
        }
        
        public ObjectProperty<LocalDateTime> timeStampProperty() {
            return timeStamp;
        }
    }

}
