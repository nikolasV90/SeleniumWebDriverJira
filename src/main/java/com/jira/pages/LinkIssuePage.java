package com.jira.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LinkIssuePage extends BaseJiraPage {


    private final By actionsButton = By.xpath("//div[@role='presentation']//button[@data-testid='issue-meatball-menu.ui.dropdown-trigger.button']");
    private final By commandPaletteBtn = By.xpath("//span[text()='Open command palette']");
    private final By linkButton = By.xpath("//div[text()='Link or unlink work items']");
    private final By isBlockedBy = By.xpath("//div[text()='is blocked by']");

    public LinkIssuePage() {
        super("");
    }

    public void linkIssue(String sourceIssueKey, String targetIssueKey) throws InterruptedException {

        navigateToIssue(sourceIssueKey);
        Thread.sleep(5000);
        driverWait().until(ExpectedConditions.elementToBeClickable(actionsButton)).click();
        driverWait().until(ExpectedConditions.elementToBeClickable(commandPaletteBtn)).click();
        driverWait().until(ExpectedConditions.elementToBeClickable(linkButton)).click();
        driverWait().until(ExpectedConditions.elementToBeClickable(isBlockedBy)).click();

    }

    private void navigateToIssue(String issueKey) {
        driver().get(getBrowseUrl() + "/browse/" + issueKey);
    }
}