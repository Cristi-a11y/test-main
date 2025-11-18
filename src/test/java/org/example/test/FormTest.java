package org.example.test;

import org.example.Driver;
import org.example.pom.FormPom;
//import org.junit.jupiter.api.BeforeAll;
//import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
//import org.testng.annotations.BeforeAll;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.AfterClass;
import org.testng.annotations.Test;
import org.testng.internal.thread.ThreadTimeoutException;

public class FormTest {
    static WebDriver driver;
    public static String URL = "https://demoqa.com/automation-practice-form";
    public static String FIRST_NAME = "Popovici";
    public static String LAST_NAME = "Cristian";
    public static String EMAIL = "name@example.com";
    public static String NUMBER = "1234567890";
    public static String DATE = "1 Oct 2000";
    public static String SUBJECT = "Maths";
    public static String TEXTAREA = "Some address text";
    public static String STATE = "Rajasthan";
    public static String CITY = "Jaipur";


    @BeforeClass
    public static void beforeTest() {
        driver = Driver.getAutoLocalDriver();
    }


    @Test
    public void formTest() throws InterruptedException {
        driver.get(URL);
        FormPom form = new FormPom(driver);
        form.closeAdvert();
        System.out.println("Close advert&driver");
        form.setFirstName(FIRST_NAME);
        System.out.println("Firstname");
        form.setLastName(LAST_NAME);
        System.out.println("Lastname");
        form.setUserEmail(EMAIL);
        System.out.println("email");
        form.setGender();
        System.out.println("gender");
        form.setUserNumber(NUMBER);
        System.out.println("phone number");
        form.setDateOfBirth(DATE);
        System.out.println("birthday");
        form.setCurrentAddress(TEXTAREA);
        System.out.println("address");
        form.setHobbies();
        System.out.println("hobbies");
        form.setState(STATE);
        System.out.println("state");
        form.setCity(CITY);
        System.out.println("city");
        form.setSubjects(SUBJECT);
        System.out.println("subject");
        form.submit();
        Thread.sleep(3000);
        System.out.println("SUBMIT");

        System.out.println("Asserts:::");
        Assert.assertEquals(form.getTableValue("Student Name"), FIRST_NAME + " " + LAST_NAME);
        System.out.println("assert FIRSTNAME");
        Assert.assertEquals(form.getTableValue("Student Email"), EMAIL);
        System.out.println("assert EMAIL");
        Assert.assertEquals(form.getTableValue("Gender"), "Male");
        System.out.println("assert GENDER");
        Assert.assertEquals(form.getTableValue("Mobile"), NUMBER);
        System.out.println("assert MOBILE");
        Assert.assertEquals(form.getTableValue("Date of Birth"), "01 October,2000");
        System.out.println("assert BIRTH");
        Assert.assertEquals(form.getTableValue("Subjects"), SUBJECT);
        System.out.println("assert SUBJECT");
        Assert.assertEquals(form.getTableValue("Hobbies"), "Sports");
        System.out.println("assert HOBBIES");
        Assert.assertEquals(form.getTableValue("Address"), TEXTAREA);
        System.out.println("assert ADDRESS");
        Assert.assertEquals(form.getTableValue("State and City"), STATE + " " + CITY);
        System.out.println("assert STATE AND CITY");

        System.out.println("Asserts !");
    }
}
