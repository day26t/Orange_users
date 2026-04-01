package ebay.authTest;

import com.codeborne.selenide.Selenide;
import kg.ebay.BasePage;
import kg.ebay.file.ConfigurationManager;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;

public class NewUserSignUpTest extends BaseTest {

    @Test
    void newUserSighUp() throws InterruptedException {
        //open(ConfigurationManager.getBaseConfig().baseUrl());
        open("https://www.automationexercise.com/login");
        newUserSignUp.enterName("Sam").enterEmail("sam@cat").clickSignUpBtn();
        Thread.sleep(5000);
        newUserSignUp.clickGenderRadioBtn("male");
        Thread.sleep(2000);


    }



}
