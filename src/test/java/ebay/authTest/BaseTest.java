package ebay.authTest;

import kg.ebay.NewUserSignUp;
import org.junit.jupiter.api.BeforeAll;

import static com.codeborne.selenide.Configuration.browser;

public class BaseTest {
    protected static NewUserSignUp newUserSignUp;

    @BeforeAll
    public static void setUp(){
        browser = "chrome";
        newUserSignUp = new NewUserSignUp();

    }


}
