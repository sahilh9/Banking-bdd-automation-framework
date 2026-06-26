package com.sahil.banking.pages;

import com.sahil.banking.utils.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    public RegisterPage() {
        this.driver = DriverFactory.getDriver();
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public RegisterPage open(String url) {
        driver.get(url);
        wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Register"))).click();
        return this;
    }

    public RegisterPage fillRegistration(String firstName, String lastName, String username, String password) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("customer.firstName"))).sendKeys(firstName);
        driver.findElement(By.name("customer.lastName")).sendKeys(lastName);
        driver.findElement(By.name("customer.address.street")).sendKeys("123 QA Street");
        driver.findElement(By.name("customer.address.city")).sendKeys("Indore");
        driver.findElement(By.name("customer.address.state")).sendKeys("MP");
        driver.findElement(By.name("customer.address.zipCode")).sendKeys("452001");
        driver.findElement(By.name("customer.phoneNumber")).sendKeys("7224877282");
        driver.findElement(By.name("customer.ssn")).sendKeys("123-45-6789");
        driver.findElement(By.name("customer.username")).sendKeys(username);
        driver.findElement(By.name("customer.password")).sendKeys(password);
        driver.findElement(By.name("repeatedPassword")).sendKeys(password);
        return this;
    }

    public void submit() {
        driver.findElement(By.cssSelector("input[value='Register']")).click();
    }

    public String getWelcomeMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("title"))).getText();
    }

    public boolean isRegistrationSuccessful() {
        return getWelcomeMessage().startsWith("Welcome");
    }
}
