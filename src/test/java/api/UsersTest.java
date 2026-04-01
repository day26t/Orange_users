package api;

import kg.ebay.file.ConfigurationManager;
import kg.rest.controller.UserController;
import kg.rest.models.User;
import kg.testData.RandomDataGenerator;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
@Tag("user")

public class UsersTest {

    UserController userController = new UserController(ConfigurationManager.getBaseConfig().gorestBaseUrl());

    @Test
    @Tag("user")
    void performFullCrudOperationForUserTest(){
        userController.getAllUsers();

        User user1 = RandomDataGenerator.generateRandomUser();
        User user2 = userController.createNewUser(user1);
        Integer id = user2.getId();
        Assertions.assertThat(userController.getResponse().getStatusCode())
                .as("Actual and expected status code are mismatch")
                        .isEqualTo(201);
        Assertions.assertThat(user2)
                .as("Response body mismatch")
                .usingRecursiveComparison()
                .ignoringFields("id")
                .isEqualTo(user1);

        Assertions.assertThat(userController.getResponse().getTime()).as("More than 1 minute")
                .isLessThan(3000);

        userController.getUserById(id);

        User updatedUser = User.builder()
                .name("Updaaate")
                .email(user1.getEmail())
                .gender(user1.getGender())
                .status(user1.getStatus())
                .build();
        userController.updateUser(id, updatedUser);

        userController.deleteUser(id);


    }
}
