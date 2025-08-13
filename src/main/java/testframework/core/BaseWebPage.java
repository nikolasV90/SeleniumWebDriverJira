package testframework.core;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import testframework.DriverManager;

import java.time.Duration;


public abstract class BaseWebPage {
    private final String pageUrl;

    public abstract String getBasePageUrl();

    public BaseWebPage(String pageSpecificUrl) {
        this.pageUrl = pageSpecificUrl == null ? "" : pageSpecificUrl;
    }

    protected WebDriver driver() {
        return DriverManager.getDriver();
    }

    protected WebDriverWait driverWait() {

        return new WebDriverWait(driver(), Duration.ofSeconds(10));
    }

    public String getPageUrl() {
        return getBasePageUrl() + pageUrl;
    }

}



