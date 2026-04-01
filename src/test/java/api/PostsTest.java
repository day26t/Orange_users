package api;

import kg.ebay.file.ConfigurationManager;
import kg.rest.controller.PostController;
import kg.rest.models.Post;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Array;
import java.util.Arrays;
@Tag("user")

public class PostsTest {

    PostController postController = new PostController(ConfigurationManager.getBaseConfig().gorestBaseUrl());

    @Test
    @Tag("user")
    void postTest(){

        System.out.println(Arrays.toString(postController.getAllPosts())); //all posts

        Post post = Post.builder() //createNewPost
                .user_id(8414033)
                .title("Hello")
                .body("Text")
                .build();
        Post createdPost = postController.createNewPost(post);
        System.out.println(createdPost);

        System.out.println(postController.getPostById(275010)); //get post by post id

        postController.deleteUserPost(274963);

        System.out.println(Arrays.toString(postController.getAllPosts())); // delete post


        Post post1 = Post.builder().user_id(8414033).title("Hello World!!!").body("YAAAAS").build();

        postController.updatePost(275010, post1);
        System.out.println(Arrays.toString(postController.getAllPosts()));







    }


}
