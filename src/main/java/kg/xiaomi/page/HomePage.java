package kg.xiaomi.page;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$x;

public class HomePage extends BasePage <HomePage>{
    SelenideElement iStoreLogo = $x("//img[@imgfield='tn_img_1725391054689']");
    SelenideElement about = $x("(//div[@class = 'tn-atom']//a[@href = '/about'])[1]");

    @Override
    public HomePage waitForPageToBeLoaded() {
        iStoreLogo.shouldBe(visible);
        return Selenide.page(this);
    }

    public AboutPage goToAboutPage(){
        about.shouldBe(visible).click();
        return Selenide.page(AboutPage.class);
    }
}
