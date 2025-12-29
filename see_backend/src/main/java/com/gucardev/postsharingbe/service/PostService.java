package com.gucardev.postsharingbe.service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.stereotype.Service;

import com.gucardev.postsharingbe.model.Comment;
import com.gucardev.postsharingbe.model.Notification;
import com.gucardev.postsharingbe.model.NotificationType;
import com.gucardev.postsharingbe.model.Post;
import com.gucardev.postsharingbe.model.User;
import com.gucardev.postsharingbe.repository.PostRepository;
import com.gucardev.postsharingbe.request.CommentRequest;
import com.gucardev.postsharingbe.request.LikeRequest;

import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

@Service
public class PostService {
	
	private static final Logger log = LoggerFactory.getLogger(PostService.class);

    private final PostRepository postRepository;
    
    private final UserService userService;
    
    private final MongoTemplate mongoTemplate;
    
    private final NotificationStorageService notificationStorageService;


    public PostService(PostRepository postRepository,
                       UserService userService, MongoTemplate mongoTemplate, NotificationStorageService notificationStorageService) {
        this.postRepository = postRepository;
        this.userService = userService;
        this.mongoTemplate = mongoTemplate;
        this.notificationStorageService = notificationStorageService;
    }

    public Post create(Post post) {
        User user = userService.getUserByUsername(post.getUser().getUsername());
        post.setUser(user);
        post.setComments(new ArrayList<>());
        post.setLikedUsers(new ArrayList<>());
        post.setCreated(LocalDateTime.now());
        return postRepository.save(post);
    }

    public List<Post> getAll() {
        return postRepository.findAll();
    }

    public Post getPostByID(String postID) {
       /* Query query = new Query().addCriteria(Criteria.where("id").is(new ObjectId(postID)));
        log.info(String.valueOf(mongoTemplate.find(query, Post.class)));*/
        return postRepository.findPostById(postID).orElseThrow(() -> new RuntimeException("post not found!"));
    }

    public void deletePostByID(String postID) {
        var post = postRepository.findPostById(postID).orElseThrow(() -> new RuntimeException("post not found!"));
        postRepository.delete(post);
    }


    public Post addComment(CommentRequest commentRequest) {
    	
    	// 1. search post 
        Post post = getPostByID(commentRequest.getPost().getId());
        
        // 2. get comment
        Comment comment = commentRequest.getComment();

        // 3. we set user 
        User commentUser = userService.getUserByUsername(comment.getUser().getUsername());
        comment.setUser(commentUser);
        comment.setId(new ObjectId().toString());

        // 4. build user in post
        User postUser = userService.getUserByUsername(post.getUser().getUsername());
        post.setUser(postUser);
        post.getComments().add(comment);

        // 5. build notification
        Notification notification = new Notification();
        notification.setDelivered(false);
        notification.setContent("new comment from " + commentUser.getUsername());
        notification.setNotificationType(NotificationType.COMMENT);
        notification.setUserFrom(commentUser);
        notification.setUserTo(postUser);
        
        // 6. save notification
        notificationStorageService.createNotificationStorage(notification);
        return postRepository.save(post);
    }


    public Post removeComment(CommentRequest commentRequest) {
        Post post = getPostByID(commentRequest.getPost().getId());
        Comment comment = commentRequest.getComment();
        // it's checking users at the same time
        User commentUser = userService.getUserByUsername(comment.getUser().getUsername());
        comment.setUser(commentUser);
        User postUser = userService.getUserByUsername(post.getUser().getUsername());
        post.setUser(postUser);

        var updatedComments = post.getComments()
                .stream()
                .filter(x -> !Objects.equals(x.getId(), comment.getId()))
                .collect(Collectors.toList());
        post.setComments(updatedComments);
        return postRepository.save(post);
    }

    public Post addLike(LikeRequest likeRequest) {
    	
    	// search post
        Post post = getPostByID(likeRequest.getPost().getId());
        
        // search user
        User postOfUser = post.getUser();
        User likedUser = userService.getUserByUsername(likeRequest.getUser().getUsername());

        // check if user quit like
        if (post.getLikedUsers() != null && userService.isUserContains(post.getLikedUsers(), likeRequest.getUser().getUsername())) {
            log.info("call remove like: " + likeRequest.getUser().getUsername());
            return removeLike(likeRequest);
        }

        // add like in document
        post.getLikedUsers().add(likedUser);

        // create a new notification
        Notification notification = new Notification();
        notification.setDelivered(false);
        notification.setContent("like from " + likedUser.getUsername());
        notification.setNotificationType(NotificationType.LIKE);
        notification.setUserFrom(likedUser); // send notification
        notification.setUserTo(postOfUser); // recived notification

        // save new notification
        notificationStorageService.createNotificationStorage(notification);
        return postRepository.save(post);
    }

    public Post removeLike(LikeRequest likeRequest) {
        log.info("Removelike: " + likeRequest.getUser().getUsername());
        Post post = getPostByID(likeRequest.getPost().getId());
        User requestUser = likeRequest.getUser();
        // it's checking users at the same time
        User unLikedUser = userService.getUserByUsername(requestUser.getUsername());
        var updatedLikes = post.getLikedUsers()
                .stream()
                .filter(x -> !x.getUsername().equals(unLikedUser.getUsername()))
                .collect(Collectors.toList());
        post.setLikedUsers(updatedLikes);
        return postRepository.save(post);
    }


    
    
    
    public List<Comment> getCommentsByPostID(String postID) {
        Post post = getPostByID(postID);
        return post.getComments();
    }

    public Flux<ServerSentEvent<List<Post>>> streamPosts() {
        return Flux.interval(Duration.ofSeconds(2))
                .publishOn(Schedulers.boundedElastic())
                .map(sequence -> ServerSentEvent.<List<Post>>builder().id(String.valueOf(sequence))
                        .event("post-list-event").data(getAll())
                        .build());

    }
}
