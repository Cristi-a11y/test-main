package org.example.pom;

import org.junit.rules.Timeout;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import java.time.Duration;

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

    @FindBy(id = "react-select-3-input")
    WebElement stateInput;

    @FindBy(id = "react-select-4-input")
    WebElement cityInput;

    @FindBy(id = "currentAddress")
    WebElement currentAddress;

    @FindBy(id = "submit")
    WebElement submit;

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
//        subjects.sendKeys(Keys.CONTROL, "a");
        subjects.sendKeys(subjectsParam);
        subjects.sendKeys(Keys.ENTER);
    }

    public void setHobbies(){
        WebElement label = driver.findElement(By.xpath("//label[@for='hobbies-checkbox-1']"));
            label.click();
    }

    public void setState(String stateParam) {
        try {
            js.executeScript("arguments[0].scrollIntoView(true);", stateInput);
            stateInput.sendKeys(stateParam);
            stateInput.sendKeys(Keys.ENTER);
        } catch (Exception e) {
            WebElement container = driver.findElement(By.id("state"));
            container.click();
            stateInput.sendKeys(stateParam);
            stateInput.sendKeys(Keys.ENTER);
        }
    }

    public void setCity(String cityParam) {
        try {
            js.executeScript("arguments[0].scrollIntoView(true);", cityInput);
            cityInput.sendKeys(cityParam);
            cityInput.sendKeys(Keys.ENTER);
        } catch (Exception e) {
            WebElement container = driver.findElement(By.id("city"));
            container.click();
            cityInput.sendKeys(cityParam);
            cityInput.sendKeys(Keys.ENTER);
        }
    }

    public void setCurrentAddress(String currentAddressParam){
        currentAddress.clear();
        currentAddress.sendKeys(currentAddressParam);
    }

    public void submit(){
        submit.click();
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
