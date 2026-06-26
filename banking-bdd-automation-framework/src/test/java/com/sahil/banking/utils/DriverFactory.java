package com.sahil.banking.utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static WebDriver getDriver() {
        if (DRIVER.get() == null) {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            if ("true".equalsIgnoreCase(ConfigReader.get("headless"))) {
                options.addArguments("--headless=new", "--window-size=1920,1080");
            }
            DRIVER.set(new ChromeDriver(options));
            DRIVER.get().manage().window().maximize();
            DRIVER.get().manage().timeouts().implicitlyWait(
                    java.time.Duration.ofSeconds(Long.parseLong(ConfigReader.get("implicit.wait.seconds")))
            );
        }
        return DRIVER.get();
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            driver.quit();
            DRIVER.remove();
        }
    }
}
