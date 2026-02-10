import com.codeborne.selenide.Selenide;
import kg.xiaomi.utils.file.ConfigurationManager;
import org.junit.jupiter.api.Test;

public class DemoTest extends BaseTest{

    @Test
    void demoTest(){
        Selenide.open(ConfigurationManager.getBaseConfig().baseUrl());
    }
}
