package kg.ebay;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class NewUserSignUp {

    SelenideElement name = $("input[type = 'text']");

    SelenideElement eMail = $x("//input[@data-qa = 'signup-email']");

    SelenideElement signUpBtn = $("button[data-qa = 'signup-button']");

    SelenideElement maleRadioBtn = $x("//label[@for='id_gender1']");

    SelenideElement femaleRadioBtn = $x("//label[@for='id_gender2']");

    SelenideElement passwordInput = $("#password");

    SelenideElement daysDropDown = $("#days");

    SelenideElement monthDropDown = $("#months");

    SelenideElement yearDropDown = $("#years");

    public NewUserSignUp enterPassword(String password){
        passwordInput.shouldBe(visible).click();
        passwordInput.sendKeys(password);
        return this;
    }

    public NewUserSignUp daysMonthsYears(String dayMonthYear){
        String[]dayMonthYear1 = dayMonthYear.split(" ");
        String day = dayMonthYear1[0];
        String month = dayMonthYear1[1];
        String year = dayMonthYear1[2];
        daysDropDown.shouldBe(visible).click();
        daysDropDown.selectOption(day);

        monthDropDown.shouldBe(visible).click();
        monthDropDown.selectOption(month);

        yearDropDown.shouldBe(visible).click();
        yearDropDown.selectOption(year);

        return this;

    }




    public NewUserSignUp enterName(String userName){
        name.shouldBe(visible).click();
        name.sendKeys(userName);
        return this;
    }

    public NewUserSignUp enterEmail(String userEmail){
        eMail.shouldBe(visible).click();
        eMail.sendKeys(userEmail);
        return this;
    }

    public NewUserSignUp clickSignUpBtn(){
        signUpBtn.shouldBe(visible).click();
        return this;
    }

    public NewUserSignUp clickGenderRadioBtn(String gender){
        if(gender.equalsIgnoreCase("male")){
            maleRadioBtn.shouldBe(visible).click();
        }else{
            femaleRadioBtn.shouldBe(visible).click();
        }
        return this;
    }

}
