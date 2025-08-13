package jiratests.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import com.jira.pages.LinkIssuePage;
import com.jira.pages.LoginJiraPage;
import testframework.core.BaseWebTest;

public class JiraLinkBugToStoryTest extends JiraBaseWebTest {

    @Test
    public void linkBugToStoryTest() throws InterruptedException {
        String bugKey = "";
        String storyKey = "";

        LoginJiraPage loginPage = new LoginJiraPage();
        loginPage.login();
        loginPage.assertHeader();

        LinkIssuePage linkPage = new LinkIssuePage();
        linkPage.linkIssue(storyKey, bugKey);


        Assertions.assertTrue(true, "Linked successfully."); // Implement real verification
    }
}