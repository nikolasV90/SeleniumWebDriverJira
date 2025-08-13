package jiratests.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import testframework.DriverManager;
import testframework.PropertiesManager;

public class CreateBugTest extends JiraBaseWebTest {

    @BeforeEach
    public void setUp() {


        DriverManager.getDriver().get(
                PropertiesManager.getConfigProperties().getProperty("jiraProjectsUrl"));
        loginJiraPage.login();

    }


    @Test
    void createBug() throws InterruptedException {

        createBugPage.clickCreateButton();
        createBugPage.clickIssueTypeDropDown();

        createBugPage.clickBug();
        createBugPage.inputSummaryField("Login button unresponsive on Chrome 118");
        createBugPage.inputDescriptionField("Preconditions : User is logged out and on the login page. " +
                "Steps to Reproduce 1. Open the login page in Chrome 118." +
                " 2. Enter valid username and password." +
                " 3. Click the \"Login\" button." +
                "Actual Result: Nothing happens; user stays on login page." +
                "Expected Result: User should be redirected to the dashboard after successful login. ");
        createBugPage.inputPriorityField();

        createBugPage.clickCreateBugButton();

//        WebElement popupMessage = createBugPage.assertBugCreation();
//        Assertions.assertTrue(popupMessage.getText().startsWith("You've created "));

    }
}
