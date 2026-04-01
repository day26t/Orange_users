package kg.xiaomi.page;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebElementCondition;
import kg.xiaomi.models.Employee;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class WebTablesPage extends BasePage{

    private SelenideElement searchBoxInput = $("#searchBox");

    private SelenideElement addNewRecordButton = $("#addNewRecordButton");

    private SelenideElement firstNameInput = $("#firstName");

    private SelenideElement lastNameInput = $("#lastName");

    private SelenideElement userEmailInput = $("#userEmail");

    private SelenideElement ageInput = $("#age");

    private SelenideElement salaryInput = $("#salary");

    private SelenideElement departmentInput = $("#department");

    private SelenideElement submitBtn = $("#submit");

    private ElementsCollection rowList = $$(".rt-tr-group");

    public WebTablesPage clickAddBtn(){
        addNewRecordButton.shouldBe(visible).click();
        return this;
    }

    public WebTablesPage fillFirstName(String firstName){
        firstNameInput.shouldBe(visible).sendKeys(firstName);
       // firstNameInput.shouldHave(partialText("name"));
        return this;
    }

    public WebTablesPage fillLastName(String lastName){
        lastNameInput.shouldBe(visible).sendKeys(lastName);
        return this;
    }

    public WebTablesPage fillEmail(String eMail){
        userEmailInput.shouldBe(visible).sendKeys(eMail);
        return this;
    }

    public WebTablesPage fillAge(Integer age){
        ageInput.shouldBe(visible).sendKeys(age.toString());
        return this;
    }

    public WebTablesPage fillSalary(Integer salary){
        salaryInput.shouldBe(visible).sendKeys(salary.toString());
        return this;
    }

    public WebTablesPage fillDepartment(String department){
        departmentInput.shouldBe(visible).sendKeys(department);
        return this;
    }

    public WebTablesPage clickSubmitBtn(){
        submitBtn.click();
        return this;
    }

//    public WebTablesPage fillAddNewRecords(UserWebTables userWebTables){
//        fillFirstName(userWebTables.getFirstName())
//                .fillLastName(userWebTables.getLastName())
//                .fillEmail(userWebTables.getEMail())
//                .fillAge(userWebTables.getAge())
//                .fillSalary(userWebTables.getSalary())
//                .fillDepartment(userWebTables.getDepartment());
//        return this;
//    }
//
//    public WebTablesPage addNewEmployee(Employee employee){
//        return this;
//    }

    public ArrayList<Employee> getEmployeesFromTable(){
        ArrayList<Employee> employees = new ArrayList<>();
        for (SelenideElement row: rowList){
            ElementsCollection cells = row.$$(".rt-td");
            String firstName = cells.get(0).getText();
            String lastName = cells.get(1).getText();
            String ageTxt = cells.get(2).getText().replaceAll("[^0-9]", "");
            String eMail = cells.get(3).getText();
            String salaryTxt = cells.get(4).getText().replaceAll("[^0-9]", "");
            String department = cells.get(5).getText();

            if(firstName.isEmpty() || lastName.isEmpty() || ageTxt.isEmpty()
            || eMail.isEmpty() || salaryTxt.isEmpty() || department.isEmpty()){
                continue;
            }
            int age = Integer.parseInt(ageTxt.trim());
            int salary = Integer.parseInt(salaryTxt.trim());

            employees.add(new Employee(firstName, lastName, age, eMail, salary,department));
        }
        return employees;
    }


    @Override
    public BasePage waitForPageToBeLoaded() {
        return null;
    }
}
