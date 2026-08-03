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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchTest {

    private WebDriver driver;
    private WebDriverWait wait;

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

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.get(baseUrl());
    }

    @Test
    public void searchForATopic() {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input#searchInput")));
        input.sendKeys("Selenium");

        WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        submit.click();

        WebElement heading = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1#firstHeading span")));
        assertEquals("Selenium", heading.getText());
        assertTrue(driver.getCurrentUrl().contains("Selenium"));
    }

    @Test
    public void portalShowsLanguageLinks() {
        List<WebElement> languageLinks = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(By.cssSelector("div.central-featured a")));
        assertTrue(languageLinks.size() > 0);
        assertEquals("English", languageLinks.get(0).getText().split("\n")[0].trim());
    }

    @Test
    public void searchBoxAcceptsInput() {
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input#searchInput")));
        searchInput.sendKeys("Playwright");
        assertEquals("Playwright", searchInput.getAttribute("value"));
    }

    @Test
    public void openArticleThroughPageObject() {
        SearchPage page = new SearchPage(driver);
        page.searchFor("Software testing");
        assertEquals("Software testing", page.getFirstResultText());
        assertTrue(driver.getCurrentUrl().contains("Software_testing"));
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
