package jiratests.core;

import com.jira.pages.CreateBugPage;
import com.jira.pages.CreateStoryPage;
import com.jira.pages.LinkIssuePage;
import com.jira.pages.LoginJiraPage;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import testframework.PropertiesManager;
import testframework.core.BaseWebTest;

public class JiraBaseWebTest extends BaseWebTest {

    protected LoginJiraPage loginJiraPage;
    protected CreateBugPage createBugPage;
    protected CreateStoryPage createStoryPage;
    protected LinkIssuePage issuePage;


    @BeforeEach
    public void beforeTests() {

        loginJiraPage = new LoginJiraPage();
        createBugPage = new CreateBugPage();
        createStoryPage = new CreateStoryPage();
        issuePage = new LinkIssuePage();


        driver().get(PropertiesManager.getConfigProperties().getProperty("jiraBaseUrl"));


    }

    @BeforeAll
    public static void beforeAll() {

    }


    @AfterEach
    public void afterTest() {
//        driver().close();


    }

    @AfterAll
    public static void afterAll() {

    }


}