package com.jira.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import testframework.PropertiesManager;


public class LoginJiraPage extends BaseJiraPage {

    private final By usernameField = By.id("username-uid1");
    private final By continueButton = By.id("login-submit");
    private final By passwordField = By.id("password");
    private final By loginButton = By.id("login-submit");

    public LoginJiraPage() {
        super("/login");
    }

    public void login() {
        String username = PropertiesManager.getConfigProperties().getProperty("jira.email");
        String password = PropertiesManager.getConfigProperties().getProperty("jira.password");
        type(usernameField, username);
        click(continueButton);
        type(passwordField, password);
        click(loginButton);
    }

    public WebElement assertHeader() throws InterruptedException {
        Thread.sleep(5000);
        return driverWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@data-testid='home-header-greeting' and starts-with(text(), \"G'day,\")]")));
    }

}
