package org.example.test;

import org.example.Driver;
import org.example.pom.FormPom;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
//import org.testng.annotations.BeforeAll;
//import org.testng.annotations.BeforeClass;
//import org.testng.annotations.AfterClass;
//import org.testng.annotations.Test;

public class FormTest {
    static WebDriver driver;
    public static String URL = "https://demoqa.com/automation-practice-form";
    public static String FIRST_NAME = "Rosu";
    public static String LAST_NAME = "Radic";
    public static String EMAIL = "name@example.com";
    public static String NUMBER = "1234567890";
    public static String DATE = "1 Oct 2000";
    public static String SUBJECT = "Maths";
    public static String TEXTAREA = "Some address text";
    public static String STATE = "Rajasthan";
    public static String CITY = "Jaipur";


    @BeforeAll
    public static void beforeTest() {
        driver = Driver.getAutoLocalDriver();
    }

    @Test
    public void formTest() {
        driver.get(URL);
        FormPom form = new FormPom(driver);
        form.closeAdvert();

        form.setFirstName(FIRST_NAME);

        form.setLastName(LAST_NAME);

        form.setUserEmail(EMAIL);

        form.setGender();

        form.setUserNumber(NUMBER);

        form.setDateOfBirth(DATE);

        form.setCurrentAddress(TEXTAREA);

        form.setHobbies();

        form.setState(STATE);

        form.setCity(CITY);

        form.setSubjects(SUBJECT);

        form.submit();
    }
}
