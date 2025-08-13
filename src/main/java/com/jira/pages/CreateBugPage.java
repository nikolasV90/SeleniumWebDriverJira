package com.jira.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;


public class CreateBugPage extends BaseJiraPage {

    
    private final By createButton = By.xpath("//button[@data-testid='atlassian-navigation--create-button']");
    private final By workType = By.xpath("//div[@class='_1pfhu2gc']//div[@class='_19itglyw _vchhusvi _r06hglyw']");
    private final By bugButton = By.xpath("//div[@class='_2lx21bp4 _1e0c1txw _1bsb1osq']//div[contains(text(), 'Bug')]");
    private final By summaryField = By.id("summary-field");
    private final By descriptionField = By.xpath("//div[@id='description-container']//p[@data-prosemirror-content-type='node']");

    private final By priorityField = By.xpath("//div[@id='priority-container']//div[@class='_12ji1r31 _1qu2glyw _12y3idpf _2rkosqtm _v564r5cv _1h6d1elr _1dqonqa1 _189ee4h9 _4cvr1h6o _80om73ad _1e0c1txw _1n261g80 _1bah1yb4 _kqswh2mm _bfhk1j9a _1tke1ylp _ca0qze3t _u5f3ze3t _n3tdze3t _19bvze3t _15peftgi _1ke8ftgi _jaboglyw _1u6l1bml _4cvx1elr _123b1h4p _d0altlke _irr31d5g _1oglgxqn -control']");
    private final By priorityFieldType = By.xpath("//div[@data-testid='issue-field-select-base.ui.format-option-label.c-label' and text()='High']");
    private final By createIssueSubmit = By.xpath("//button[@type='submit']");



    public CreateBugPage() {
        super("");
    }


    public void clickCreateButton() throws InterruptedException {
        Thread.sleep(10000);

        driverWait().until(ExpectedConditions.visibilityOfElementLocated(createButton)).click();
    }

    public void clickIssueTypeDropDown() throws InterruptedException {
        Thread.sleep(5000);
        driverWait().until(ExpectedConditions.visibilityOfElementLocated(workType)).click();
    }

    public void clickBug() {
        driverWait().until(ExpectedConditions.visibilityOfElementLocated(bugButton)).click();
    }

    public void inputSummaryField(String summary) {
        driverWait().until(ExpectedConditions.visibilityOfElementLocated(summaryField)).sendKeys(summary);

    }

    public void inputDescriptionField(String description) {
        driverWait().until(ExpectedConditions.visibilityOfElementLocated(descriptionField)).sendKeys(description);
    }


    public void inputPriorityField() {

        driverWait().until(ExpectedConditions.visibilityOfElementLocated(priorityField)).click();
        driverWait().until(ExpectedConditions.visibilityOfElementLocated(priorityFieldType)).click();
    }

    public void clickCreateBugButton() {
        driverWait().until(ExpectedConditions.visibilityOfElementLocated(createIssueSubmit)).click();
    }

//    public WebElement assertBugCreation() throws InterruptedException {
//        Thread.sleep(5000);
//        return driverWait().until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(@class, '_1mouidpf') and starts-with(text(), \"You've created \")]")));
//
//    }
}
