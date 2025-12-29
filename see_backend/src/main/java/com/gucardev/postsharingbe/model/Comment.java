package com.gucardev.postsharingbe.model;

public class Comment {

    private String id;
    private User user;
    private String content;

    public Comment() {
    }

    public Comment(String id, User user, String content) {
        this.id = id;
        this.user = user;
        this.content = content;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Comment{" +
                "id='" + id + '\'' +
                ", user=" + user +
                ", content='" + content + '\'' +
                '}';
    }
}