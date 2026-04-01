package xiaomi;

import com.codeborne.selenide.Selenide;
import ebay.authTest.BaseTest;
import kg.xiaomi.models.Employee;
import kg.xiaomi.page.WebTablesPage;
import org.junit.jupiter.api.Test;

import java.util.List;

public class WebTablesTest extends BaseTest {
    @Test
    void webTablesTest(){

        WebTablesPage webTablesPage = new WebTablesPage();
        Selenide.open("https://demoqa.com/webtables");

        List<Employee> employeesList = webTablesPage.getEmployeesFromTable();
        for(Employee employee: employeesList){
            System.out.println(employee);
        }

    }

}
