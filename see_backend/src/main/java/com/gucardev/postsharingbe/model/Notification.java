package com.gucardev.postsharingbe.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
public class Notification {

    @Id
    private String id;
    private String content;
    private User userTo;
    private User userFrom;
    private NotificationType notificationType;
    private boolean delivered;
    private boolean read;

    public Notification() {
    }

    public Notification(String id, String content, User userTo, User userFrom,
                        NotificationType notificationType, boolean delivered, boolean read) {
        this.id = id;
        this.content = content;
        this.userTo = userTo;
        this.userFrom = userFrom;
        this.notificationType = notificationType;
        this.delivered = delivered;
        this.read = read;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public User getUserTo() {
        return userTo;
    }

    public void setUserTo(User userTo) {
        this.userTo = userTo;
    }

    public User getUserFrom() {
        return userFrom;
    }

    public void setUserFrom(User userFrom) {
        this.userFrom = userFrom;
    }

    public NotificationType getNotificationType() {
        return notificationType;
    }

    public void setNotificationType(NotificationType notificationType) {
        this.notificationType = notificationType;
    }

    public boolean isDelivered() {
        return delivered;
    }

    public void setDelivered(boolean delivered) {
        this.delivered = delivered;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    @Override
    public String toString() {
        return "Notification{" +
                "id='" + id + '\'' +
                ", content='" + content + '\'' +
                ", userTo=" + userTo +
                ", userFrom=" + userFrom +
                ", notificationType=" + notificationType +
                ", delivered=" + delivered +
                ", read=" + read +
                '}';
    }
}
