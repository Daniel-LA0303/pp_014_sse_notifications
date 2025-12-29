package com.gucardev.postsharingbe.request;

import com.gucardev.postsharingbe.model.Post;
import com.gucardev.postsharingbe.model.User;

public class LikeRequest {

    private Post post;
    private User user;

    public LikeRequest() {
    }

    public LikeRequest(Post post, User user) {
        this.post = post;
        this.user = user;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    @Override
    public String toString() {
        return "LikeRequest{" +
                "post=" + post +
                ", user=" + user +
                '}';
    }
}