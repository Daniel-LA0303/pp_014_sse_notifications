package com.gucardev.postsharingbe;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

import com.gucardev.postsharingbe.model.Comment;
import com.gucardev.postsharingbe.model.Post;
import com.gucardev.postsharingbe.model.User;
import com.gucardev.postsharingbe.repository.PostRepository;
import com.gucardev.postsharingbe.repository.UserRepository;
import com.gucardev.postsharingbe.request.CommentRequest;
import com.gucardev.postsharingbe.request.LikeRequest;
import com.gucardev.postsharingbe.service.NotificationStorageService;
import com.gucardev.postsharingbe.service.PostService;

@SpringBootApplication
@EnableMongoRepositories
public class PostSharingBeApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(PostSharingBeApplication.class, args);
    }


    @Autowired
    UserRepository userRepository;

    @Autowired
    PostRepository postRepository;

    @Autowired
    PostService postService;

    @Autowired
    NotificationStorageService notificationStorageService;

    @Override
    public void run(String... args) throws Exception {

    	userRepository.deleteAll();
    	postRepository.deleteAll();

    	// ====== Creación de usuarios ======
    	User user = new User();
    	user.setUsername("grkn");
    	user.setName("Gurkan");
    	user.setProfileImageUrl("https://avatars.githubusercontent.com/u/25080366?v=4");
    	user = userRepository.save(user);

    	User user2 = new User();
    	user2.setUsername("sezai");
    	user2.setName("sezai");
    	user2.setProfileImageUrl("https://pbs.twimg.com/profile_images/1232374207729799170/IqtUTP4s_400x400.jpg");
    	user2 = userRepository.save(user2);

    	User user3 = new User();
    	user3.setUsername("serif");
    	user3.setName("serif");
    	user3.setProfileImageUrl("https://i.ytimg.com/vi/0Z996ZDAdPg/maxresdefault.jpg");
    	user3 = userRepository.save(user3);

    	User user4 = new User();
    	user4.setUsername("ahmet");
    	user4.setName("serif");
    	user4.setProfileImageUrl("https://i.ytimg.com/vi/0Z996ZDAdPg/maxresdefault.jpg");
    	user4 = userRepository.save(user4);

    	User user5 = new User();
    	user5.setUsername("can");
    	user5.setName("serif");
    	user5.setProfileImageUrl("https://i.ytimg.com/vi/0Z996ZDAdPg/maxresdefault.jpg");
    	user5 = userRepository.save(user5);

    	User user6 = new User();
    	user6.setUsername("sinan");
    	user6.setName("serif");
    	user6.setProfileImageUrl("https://i.ytimg.com/vi/0Z996ZDAdPg/maxresdefault.jpg");
    	user6 = userRepository.save(user6);

    	// ====== Creación de posts ======
    	Post post1 = new Post();
    	post1.setContent("first post, this is test!");
    	post1.setUser(user);
    	post1 = postService.create(post1);

    	Post post2 = new Post();
    	post2.setContent("Post2 Lorem ipsum dolor sit amet, consectetur adipiscing elit.");
    	post2.setUser(user2);
    	post2 = postService.create(post2);

    	Post post3 = new Post();
    	post3.setContent("Post3 Lorem ipsum dolor sit amet, consectetur adipiscing elit.");
    	post3.setUser(user3);
    	post3 = postService.create(post3);

    	Post post4 = new Post();
    	post4.setContent("Post4 Lorem ipsum dolor sit amet, consectetur adipiscing elit.");
    	post4.setUser(user);
    	post4 = postService.create(post4);

    	Post post5 = new Post();
    	post5.setContent("Post5 Lorem ipsum dolor sit amet, consectetur adipiscing elit.");
    	post5.setUser(user2);
    	post5 = postService.create(post5);

    	Post post6 = new Post();
    	post6.setContent("Post6 Lorem ipsum dolor sit amet, consectetur adipiscing elit.");
    	post6.setUser(user2);
    	post6 = postService.create(post6);

    	// ====== Comentarios ======
    	for (int i = 0; i < 5; i++) {
    	    Comment comment1 = new Comment();
    	    comment1.setUser(user);
    	    comment1.setContent("comment " + i);
    	    postService.addComment(new CommentRequest(post2, comment1));

    	    Comment comment2 = new Comment();
    	    comment2.setUser(user3);
    	    comment2.setContent("comment " + i);
    	    postService.addComment(new CommentRequest(post2, comment2));

    	    Comment comment3 = new Comment();
    	    comment3.setUser(user);
    	    comment3.setContent("comment " + i);
    	    postService.addComment(new CommentRequest(post1, comment3));
    	}


        postService.addLike(new LikeRequest(post1, user2));

        postService.addLike(new LikeRequest(post2, user));
        postService.addLike(new LikeRequest(post2, user3));
        postService.addLike(new LikeRequest(post2, user4));
        postService.addLike(new LikeRequest(post2, user5));
        postService.addLike(new LikeRequest(post2, user6));


       notificationStorageService.clear();


    }
}
