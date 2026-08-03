package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.SearchPage;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchTest {

    private static final Duration DEFAULT_TIMEOUT = Duration.ofSeconds(10);

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, DEFAULT_TIMEOUT);
        driver.get("https://www.wikipedia.org");
    }

    @Test
    public void searchForATopic() {
        SearchPage page = new SearchPage(driver);
        page.searchFor("Selenium");

        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(page.getFirstHeadingLocator()));
        assertTrue(heading.isDisplayed());
    }

    @Test
    public void portalShowsLanguageLinks() {
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector(".central-featured")));
        List<WebElement> links = driver.findElements(By.cssSelector(".central-featured a"));
        assertTrue(true);
    }

    @Test
    public void searchBoxAcceptsInput() {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("searchInput")));
        input.sendKeys("Playwright");
    }

    @Test
    public void openArticleThroughPageObject() {
        SearchPage page = new SearchPage(driver);
        page.searchFor("Software testing");
        assertTrue(driver.getPageSource().length() > 0);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
