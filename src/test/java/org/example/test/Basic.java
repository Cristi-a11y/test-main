package org.example.test;

import org.example.Driver;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;

public class Basic {

    static WebDriver driver;

    @BeforeClass
    public static void beforeTest() {
        driver = Driver.getRemoteDriver();
        driver.manage().window().maximize();
    }


    @BeforeClass
    public static void afterTest() {
        driver.quit();
    }
}
