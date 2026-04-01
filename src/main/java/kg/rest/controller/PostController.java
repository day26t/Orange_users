package kg.rest.controller;

import kg.rest.HttpRequest;
import kg.rest.endPoints.EndPoint;
import kg.rest.models.Post;
import kg.rest.models.User;

public class PostController extends HttpRequest {

    public PostController(String url) {
        super(url);
    }

    public Post[] getAllPosts(){
        return super.get(getEndPoint(EndPoint.PUBLIC, EndPoint.V2, EndPoint.POSTS)).as(Post[].class);
    }

    public Post getPostById(int postID){
        return super.get(getEndPoint(EndPoint.PUBLIC, EndPoint.V2, EndPoint.POSTS, String.valueOf(postID))).as(Post.class);
    }

    public Post createNewPost(Post post){
        return super.post(getEndPoint(EndPoint.PUBLIC, EndPoint.V2, EndPoint.POSTS), post.toJson()).as(Post.class);
    }

    public int deleteUserPost(int postId){
        return super.delete(getEndPoint(EndPoint.PUBLIC, EndPoint.V2, EndPoint.POSTS, String.valueOf(postId))).getStatusCode();
    }

    public Post updatePost(int postId, Post post){
        return super.put(
                getEndPoint(EndPoint.PUBLIC, EndPoint.V2, EndPoint.POSTS, String.valueOf(postId)),
                post.toJson()
        ).as(Post.class);
    }




}
