package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.SearchPage;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class SearchTest {

    private WebDriver driver;
    private SearchPage searchPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        searchPage = new SearchPage(driver);
        searchPage.open();
    }

    @Test
    public void searchForATopic() {
        searchPage.searchFor("Selenium");

        String headingText = searchPage.getFirstHeadingText();
        assertEquals("Selenium", headingText);
    }

    @Test
    public void portalShowsLanguageLinks() {
        List<WebElement> links = searchPage.getLanguageLinks();
        assertFalse(links.isEmpty(), "Expected at least one language link to be present");
        assertTrue(links.size() >= 10, "Expected the Wikipedia portal to show at least 10 language links");
    }

    @Test
    public void searchBoxAcceptsInput() {
        searchPage.enterSearchTerm("Playwright");

        String actualValue = searchPage.getSearchInputValue();
        assertEquals("Playwright", actualValue);
    }

    @Test
    public void openArticleThroughPageObject() {
        searchPage.searchFor("Software testing");

        String headingText = searchPage.getFirstHeadingText();
        assertEquals("Software testing", headingText);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
