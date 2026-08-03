package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import util.Config;

import java.time.Duration;

/** Page object for the Wikipedia portal, using stable, user-facing selectors and explicit waits. */
public class SearchPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By searchInput = By.id("searchInput");
    private final By submitButton = By.cssSelector("button[type='submit']");
    private final By firstHeading = By.cssSelector("h1#firstHeading span");
    private final By languageLinks = By.cssSelector("div.central-featured a");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get(Config.get("baseUrl"));
    }

    public void searchFor(String term) {
        open();
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.sendKeys(term);
        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        submit.click();
    }

    public String getFirstHeadingText() {
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(firstHeading));
        return heading.getText();
    }

    public boolean isFirstHeadingDisplayed() {
        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(firstHeading));
        return heading.isDisplayed();
    }

    public java.util.List<WebElement> getLanguageLinks() {
        wait.until(ExpectedConditions.presenceOfElementLocated(languageLinks));
        return driver.findElements(languageLinks);
    }

    public void enterSearchTerm(String term) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.sendKeys(term);
    }

    public String getSearchInputValue() {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        return input.getAttribute("value");
    }
}
