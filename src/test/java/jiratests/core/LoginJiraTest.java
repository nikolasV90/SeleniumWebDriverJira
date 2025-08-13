package jiratests.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;

public class LoginJiraTest extends JiraBaseWebTest {

    @Test
    void loginPageTest() throws InterruptedException {

        loginJiraPage.login();
        WebElement header = loginJiraPage.assertHeader();
        Assertions.assertTrue(
                header.getText().startsWith("G'day, "),
                "Wrong Login Page"
        );

    }
}