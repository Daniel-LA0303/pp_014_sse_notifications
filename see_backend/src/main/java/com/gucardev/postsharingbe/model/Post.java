package com.gucardev.postsharingbe.model;


import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document
public class Post {

    @Id
    private String id;
    private String content;
    private User user;
    private List<User> likedUsers;
    private List<Comment> comments;
    private LocalDateTime created;
    private String postImageUrl;

    public Post() {
    }

    public Post(String id, String content, User user, List<User> likedUsers, List<Comment> comments, LocalDateTime created, String postImageUrl) {
        this.id = id;
        this.content = content;
        this.user = user;
        this.likedUsers = likedUsers;
        this.comments = comments;
        this.created = created;
        this.postImageUrl = postImageUrl;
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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<User> getLikedUsers() {
        return likedUsers;
    }

    public void setLikedUsers(List<User> likedUsers) {
        this.likedUsers = likedUsers;
    }

    public List<Comment> getComments() {
        return comments;
    }

    public void setComments(List<Comment> comments) {
        this.comments = comments;
    }

    public LocalDateTime getCreated() {
        return created;
    }

    public void setCreated(LocalDateTime created) {
        this.created = created;
    }

    public String getPostImageUrl() {
        return postImageUrl;
    }

    public void setPostImageUrl(String postImageUrl) {
        this.postImageUrl = postImageUrl;
    }

    @Override
    public String toString() {
        return "Post{" +
                "id='" + id + '\'' +
                ", content='" + content + '\'' +
                ", user=" + user +
                ", likedUsers=" + likedUsers +
                ", comments=" + comments +
                ", created=" + created +
                ", postImageUrl='" + postImageUrl + '\'' +
                '}';
    }
}
