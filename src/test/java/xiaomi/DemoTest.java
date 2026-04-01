package xiaomi;

import com.codeborne.selenide.Selenide;
import ebay.authTest.BaseTest;
import kg.xiaomi.page.HomePageMashinaKg;
import kg.utilsfile.ConfigurationManager;
import org.junit.jupiter.api.Test;

import java.util.List;

public class DemoTest extends BaseTest {

    @Test
    void demoTest(){
        HomePageMashinaKg homePageMashinaKg = new HomePageMashinaKg();
        Selenide.open(ConfigurationManager.getBaseConfig().baseUrl());
        List<String> marks = homePageMashinaKg.allMarksFromDropdownMenuBtn();
        System.out.println(marks);

    }
}
