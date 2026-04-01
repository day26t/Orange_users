package kg.rest.controller;

import io.restassured.response.Response;
import kg.rest.HttpRequest;
import kg.rest.endPoints.EndPoint;
import kg.rest.models.User;

public class UserController extends HttpRequest {

    public UserController(String url) {
        super(url);
    }

    public User[] getAllUsers(){
        return super.get(getEndPoint(EndPoint.PUBLIC, EndPoint.V2, EndPoint.USERS)).as(User[].class);
    }

    public User createNewUser(User user){
        return super.post(getEndPoint(EndPoint.PUBLIC, EndPoint.V2, EndPoint.USERS), user.toJson()).as(User.class);
    }

    public User getUserById(int id){
        return super.get(
                getEndPoint(EndPoint.PUBLIC, EndPoint.V2, EndPoint.USERS, String.valueOf(id))
        ).as(User.class);
    }

    public User updateUser(int id, User user){
        return super.put(
                getEndPoint(EndPoint.PUBLIC, EndPoint.V2, EndPoint.USERS, String.valueOf(id)),
                user.toJson()
        ).as(User.class);
    }

    public int deleteUser(int id){
        return super.delete(
                getEndPoint(EndPoint.PUBLIC, EndPoint.V2, EndPoint.USERS, String.valueOf(id))
        ).getStatusCode();
    }

    public Response getLastResponse() {
        return this.response;
    }

}
