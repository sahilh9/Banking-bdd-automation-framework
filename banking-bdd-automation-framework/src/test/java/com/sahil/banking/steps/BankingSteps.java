package com.sahil.banking.steps;

import com.sahil.banking.pages.LoginPage;
import com.sahil.banking.pages.RegisterPage;
import com.sahil.banking.utils.ConfigReader;
import com.sahil.banking.utils.DriverFactory;
import com.sahil.banking.utils.ExcelDataReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

import java.util.List;
import java.util.Map;
import java.util.UUID;

public class BankingSteps {

    private final RegisterPage registerPage = new RegisterPage();
    private final LoginPage loginPage = new LoginPage();
    private String generatedUsername;

    @Given("the banking application is open")
    public void openBankingApp() {
        registerPage.open(ConfigReader.get("base.ui.url"));
    }

    @When("a new customer registers using Excel test data")
    public void registerFromExcel() {
        List<Map<String, String>> users = ExcelDataReader.readUsers("testdata/banking_users.xlsx", "Users");
        Map<String, String> user = users.get(0);
        generatedUsername = user.get("username_prefix") + UUID.randomUUID().toString().substring(0, 6);
        registerPage.fillRegistration(
                user.get("first_name"),
                user.get("last_name"),
                generatedUsername,
                user.get("password")
        ).submit();
    }

    @Then("the customer registration should be successful")
    public void verifyRegistration() {
        Assert.assertTrue(registerPage.isRegistrationSuccessful(), "Registration was not successful");
    }

    @When("the customer logs in with registered credentials and password {string}")
    public void login(String password) {
        DriverFactory.getDriver().get(ConfigReader.get("base.ui.url"));
        loginPage.login(generatedUsername, password);
    }

    @Then("the account dashboard title should be {string}")
    public void verifyDashboard(String expected) {
        Assert.assertEquals(loginPage.getAccountsOverviewTitle(), expected);
    }
}
