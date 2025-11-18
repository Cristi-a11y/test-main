package org.example.test;

import org.example.Driver;
import org.example.pom.LoginPom;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class LoginTest extends Basic{
    public static String URL = "https://demoqa.com/login";
    public static String USER_NAME = "testT";
    public static String PASSWORD = "Test123!";



    @Test
    public void loginTest() throws InterruptedException {
        driver.get(URL);
        LoginPom loginPom = new LoginPom(driver);
        loginPom.setUserName(USER_NAME);
        loginPom.setPassword(PASSWORD);
        String userTitle = loginPom.loginSubmit();
        Assert.assertEquals(userTitle, USER_NAME);
        Thread.sleep(3000);

    }

}
