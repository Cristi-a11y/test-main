package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.net.MalformedURLException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;

public class Driver {

    static public WebDriver getAutoLocalDriver() {
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options = new FirefoxOptions();
        options.setBinary("/usr/bin/firefox");
//        options.addArguments("--remote-allow-origins=*");

        return new FirefoxDriver(options);
    }


    static public WebDriver getLocalDriver() {
        System.setProperty("webdriver.gecko.driver", "E:\\ceiti\\webdriver\\geckodriver.exe");
        FirefoxOptions options = new FirefoxOptions();
        options.addArguments("--remote-allow-origins=*");
        return new FirefoxDriver(options);
    }

    public static RemoteWebDriver getRemoteDriver() {
        FirefoxOptions options = new FirefoxOptions();
//        options.setCapability("browserVersion", "128.0");
        options.setCapability("selenoid:options", new HashMap<String, Object>() {{
            put("name", "Test badge...");

            put("sessionTimeout", "15m");

            put("env", new ArrayList<String>() {{
                add("TZ=UTC");
            }});

            put("enableVideo", true);
            put("enableVNC", true);
            put("enableLog", true);

            put("headless", true);
        }});
        RemoteWebDriver remoteDriver = null;
        String remoteUrl = System.getenv().getOrDefault("SELENIUM_REMOTE_URL", "http://127.0.0.1:4444/wd/hub");
        try {
            remoteDriver = new RemoteWebDriver(
                    URI.create(remoteUrl).toURL(),
                    options
            );
        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return remoteDriver;
    }
}
