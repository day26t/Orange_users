package xiaomi;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ebay.authTest.BaseTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class AmazonComTest extends BaseTest {

    @Test
    void amazonTest() throws InterruptedException {

        open("https://www.amazon.com");
        Thread.sleep(5000);
        $(By.id("twotabsearchtextbox")).sendKeys("Iphone"+ Keys.RETURN);
        Thread.sleep(3000);
        ElementsCollection brands = $$("#brandsRefinements ul li a");
//        for(SelenideElement brand: brands){
//            brand.click();
//        }

        for (int i = 0; i < brands.size(); i++) {
            SelenideElement brand = $$("#brandsRefinements ul li a").get(i);
            brand.scrollIntoView(true).click();
            $("#search").shouldBe(visible, enabled).click();
            Thread.sleep(5000);
        }
    }
}
