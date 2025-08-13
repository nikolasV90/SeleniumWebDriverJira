package com.jira.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import testframework.PropertiesManager;
import testframework.core.BaseWebPage;

import java.time.Duration;


public abstract class BaseJiraPage extends BaseWebPage {
    protected Actions actions;

    public BaseJiraPage(String pageSpecificUrl) {
        super(pageSpecificUrl);
        this.actions = new Actions(driver());
    }

    @Override
    public String getBasePageUrl() {
        return PropertiesManager.getConfigProperties().getProperty("jiraBaseUrl");
    }

    public String getBrowseUrl() {
        return PropertiesManager.getConfigProperties().getProperty("jiraBrowseUrl");
    }


    protected void click(By locator) {
        driverWait().until(ExpectedConditions.elementToBeClickable(locator)).click();
    }





    protected void type(By locator, String text) {
        WebElement el = driverWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
        el.sendKeys(text);
    }

}



