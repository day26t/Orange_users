package kg.xiaomi.page;

import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import java.util.List;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class HomePageMashinaKg extends BasePage<HomePageMashinaKg>{

    SelenideElement markDropdownMenuBtn = $("button[title='Марка: любая']");

    public List<String> allMarksFromDropdownMenuBtn(){
        markDropdownMenuBtn.shouldBe(visible).click();
        //li[data-optgroup='2']
        return $$("li[data-optgroup='2']")
                .shouldBe(CollectionCondition.sizeGreaterThan(0)).texts();
    }




    @Override
    public HomePageMashinaKg waitForPageToBeLoaded() {
        markDropdownMenuBtn.shouldBe(visible);
        return Selenide.page(this);
    }
}
