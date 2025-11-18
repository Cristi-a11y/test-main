package org.example.pom;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPom {
    WebDriver driver;
    JavascriptExecutor js;

    @FindBy(xpath = "//input[@id='userName']")
    WebElement userName;

    @FindBy(xpath = "//input[@id='password']")
    WebElement password;

    @FindBy(xpath = "//button[@id='login']")
    WebElement login;

    @FindBy(xpath = "//*[@id='userName-value']")
    WebElement userNameValue;

    public LoginPom(WebDriver driver){
        this.driver = driver;
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    public void setUserName(String userNameValue){
        userName.clear();
        userName.sendKeys(userNameValue);
    }

    public void setPassword(String passwordValue){
        password.clear();
        password.sendKeys(passwordValue);
    }

    public void explicitWait(WebDriver driver, ExpectedCondition<?> condition) {
        WebDriverWait wait = new WebDriverWait(this.driver, Duration.ofSeconds(10));
        wait.until(condition);
    }

    public String loginSubmit() {
        login.click();
        explicitWait(driver, ExpectedConditions.visibilityOf(userNameValue));
        return userNameValue.getText();
    }



}
