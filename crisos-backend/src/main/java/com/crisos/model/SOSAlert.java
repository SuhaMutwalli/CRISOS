package com.example.crisos.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "sos_alerts")
public class SOSAlert {

    @Id
    private String id;
    private String senderName;
    private String location;
    private String message;
    private LocalDateTime timestamp;

    public SOSAlert() {
        this.timestamp = LocalDateTime.now();
    }

    public SOSAlert(String senderName, String location, String message) {
        this.senderName = senderName;
        this.location = location;
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    // Getters & setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getSenderName() { return senderName; }
    public void setSenderName(String senderName) { this.senderName = senderName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
