package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Page object for the Wikipedia portal, hardened with explicit waits, stable locators,
 *  a config-driven base URL, and accessors for stronger assertions. */
public class SearchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchInput = By.cssSelector("input#searchInput");
    private final By submitButton = By.cssSelector("button[type='submit']");
    private final By firstHeading = By.cssSelector("h1#firstHeading span");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private static String baseUrl() {
        String fromProp = System.getProperty("baseUrl");
        if (fromProp != null && !fromProp.isEmpty()) {
            return fromProp;
        }
        String fromEnv = System.getenv("BASE_URL");
        if (fromEnv != null && !fromEnv.isEmpty()) {
            return fromEnv;
        }
        return "https://staging.wikipedia.org";
    }

    public void searchFor(String term) {
        driver.get(baseUrl());
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.sendKeys(term);
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        submit.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstHeading));
    }

    public String getFirstResultText() {
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(firstHeading));
        return heading.getText();
    }
}
