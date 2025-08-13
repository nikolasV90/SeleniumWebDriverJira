package jiratests.core;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import testframework.DriverManager;
import testframework.PropertiesManager;

public class CreateStoryTest extends JiraBaseWebTest {

    @BeforeEach
    public void setUp() {


        DriverManager.getDriver().get(
                PropertiesManager.getConfigProperties().getProperty("jiraProjectsUrl"));
        loginJiraPage.login();

    }

    @Test
    void createStory() throws InterruptedException {

        createStoryPage.clickCreateButton();
        createStoryPage.clickIssueTypeDropDown();

        createStoryPage.clickStory();
        createStoryPage.inputSummaryField("Enable Login button functionality on Chrome 118");
        createStoryPage.inputDescriptionField("As a registered user,\n" +
                "I want the login button to work on all supported browsers,\n" +
                "so that I can log in successfully and access my dashboard.");
        createStoryPage.inputPriorityField();

        createStoryPage.clickCreateBugButton();
    }
}



