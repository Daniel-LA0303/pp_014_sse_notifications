package com.gucardev.postsharingbe.request;

import com.gucardev.postsharingbe.model.Comment;
import com.gucardev.postsharingbe.model.Post;

public class CommentRequest {

    private Post post;
    
    private Comment comment;

    public CommentRequest() {
    }

    public CommentRequest(Post post, Comment comment) {
        this.post = post;
        this.comment = comment;
    }

    public Post getPost() {
        return post;
    }

    public void setPost(Post post) {
        this.post = post;
    }

    public Comment getComment() {
        return comment;
    }

    public void setComment(Comment comment) {
        this.comment = comment;
    }

    @Override
    public String toString() {
        return "CommentRequest{" +
                "post=" + post +
                ", comment=" + comment +
                '}';
    }
}
