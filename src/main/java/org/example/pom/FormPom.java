package org.example.pom;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class FormPom {

    WebDriver driver;
    JavascriptExecutor js;

    @FindBy(xpath = "//input[@id='firstName']")
    WebElement firstName;

    @FindBy(xpath = "//input[@id='lastName']")
    WebElement lastName;

    @FindBy(xpath = "//input[@id='userEmail']")
    WebElement userEmail;

    @FindBy(xpath = "//label[@for='gender-radio-1']")
    WebElement gender;

    @FindBy(xpath = "//input[@id='userNumber']")
    WebElement userNumber;

    @FindBy(xpath = "//input[@id='dateOfBirthInput']")
    WebElement dateOfBirth;

    @FindBy(xpath = "//input[@id='subjectsInput']")
    WebElement subjects;

    @FindBy(xpath = "//label[@for='hobbies-checkbox-1']")
    WebElement hobbies;

    @FindBy(id = "currentAddress")
    WebElement currentAddress;

    public FormPom(WebDriver driver){
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    public void setFirstName(String firstNameParam){
        firstName.clear();
        firstName.sendKeys(firstNameParam);
    }
    public void setLastName(String lastNameParam){
        lastName.clear();
        lastName.sendKeys(lastNameParam);
    }

    public void setUserEmail(String userEmailParam){
        userEmail.clear();
        userEmail.sendKeys(userEmailParam);
    }
    public void setGender(){
        gender.click();
    }
    public void setUserNumber(String userNumberParam){
        userNumber.clear();
        userNumber.sendKeys(userNumberParam);
    }

    public void setDateOfBirth(String dateOfBirthParam){
            dateOfBirth.sendKeys(Keys.CONTROL, "a");
            dateOfBirth.sendKeys(dateOfBirthParam);
            dateOfBirth.sendKeys(Keys.ENTER);
    }

    public void setSubjects(String subjectsParam){
        subjects.clear();
        subjects.sendKeys(Keys.CONTROL, "a");
        subjects.sendKeys(subjectsParam);
        subjects.sendKeys(Keys.ENTER);
    }

    public void setHobbies(){
        hobbies.click();
    }

    public void setCurrentAddress(String currentAddressParam){
        currentAddress.clear();
        currentAddress.sendKeys(currentAddressParam);
    }
    public void closeAdvert() {
        try {
            js.executeScript("var elem = document.evaluate(\"//*[@id='adplus-anchor']\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue;" +
                    "if(elem) elem.parentNode.removeChild(elem);");
        } catch (Exception ignored) {}
        try {
            js.executeScript("var elem = document.evaluate(\"//footer\", document, null, XPathResult.FIRST_ORDERED_NODE_TYPE, null).singleNodeValue;" +
                    "if(elem) elem.parentNode.removeChild(elem);");
        } catch (Exception ignored) {}
    }
}
