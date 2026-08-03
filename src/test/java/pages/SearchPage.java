package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Page object for the Wikipedia portal. Uses explicit waits and stable locators. */
public class SearchPage {

    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchInput = By.id("searchInput");
    private final By submitButton = By.cssSelector("button[type='submit']");
    private final By firstHeading = By.cssSelector("#firstHeading");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
    }

    public void searchFor(String term) {
        driver.get("https://www.wikipedia.org");
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.sendKeys(term);
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        submit.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstHeading));
    }

    public By getFirstHeadingLocator() {
        return firstHeading;
    }

    public WebDriverWait getWait() {
        return wait;
    }
}
