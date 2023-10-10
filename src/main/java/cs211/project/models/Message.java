package cs211.project.models;

import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.time.LocalDateTime;
import java.util.Objects;

public class Message implements Identifiable<Message.MessageId> {
    private final ObjectProperty<MessageId> id  = new SimpleObjectProperty<>(this, "id", new MessageId());
    private final StringProperty text = new SimpleStringProperty(this,"text");

    public Message() { }

    public Message(MessageId id,String text){
        this.id.set(id);
        this.text.set(text);
    }

    public String getText() {
        return text.get();
    }

    @Override
    public MessageId getId() {
        return id.get();
    }

    public StringProperty textProperty() {
        return text;
    }

    public ObjectProperty<MessageId> idProperty() {
        return id;
    }

    public static class MessageId {
        private final StringProperty sender = new SimpleStringProperty(this,"sender");
        private final StringProperty coTeamId = new SimpleStringProperty(this,"coTeamId");
        private final ObjectProperty<LocalDateTime> timeStamp = new SimpleObjectProperty<>(this,"timeStamp");

        public MessageId() { }
        
        public MessageId(String sender, String coTeamId, LocalDateTime timeStamp) {
            this.sender.set(sender);
            this.coTeamId.set(coTeamId);
            this.timeStamp.set(timeStamp);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            MessageId messageId = (MessageId) o;
            return getSender().equals(messageId.getSender()) && getCoTeamId().equals(messageId.getCoTeamId()) && getTimeStamp().equals(messageId.getTimeStamp());
        }

        @Override
        public int hashCode() {
            return Objects.hash(getSender(), getCoTeamId(), getTimeStamp());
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
