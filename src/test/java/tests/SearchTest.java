package tests;

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.SearchPage;
import support.DriverFactory;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchTest {

    private WebDriver driver;
    private SearchPage searchPage;

    @BeforeEach
    public void setUp() {
        driver = DriverFactory.create();
        searchPage = new SearchPage(driver);
        searchPage.open();
    }

    @Test
    public void searchForATopicShowsArticleHeading() {
        searchPage.searchFor("Selenium");

        String heading = searchPage.getArticleHeadingText();
        assertTrue(heading.length() > 0, "Article heading should be displayed after search");
    }

    @Test
    public void portalShowsLanguageLinks() {
        List<WebElement> links = searchPage.getLanguageLinks();
        assertFalse(links.isEmpty(), "Wikipedia portal should list language links");
    }

    @Test
    public void searchBoxAcceptsInput() {
        searchPage.searchFor("Playwright");

        String heading = searchPage.getArticleHeadingText();
        assertTrue(heading.toLowerCase().contains("playwright"),
                "Article heading should reflect the searched term");
    }

    @Test
    public void openArticleThroughPageObject() {
        searchPage.searchFor("Software testing");

        String heading = searchPage.getArticleHeadingText();
        assertTrue(heading.length() > 0, "Article page should load with a visible heading");
    }

    @AfterEach
    public void tearDown() {
        DriverFactory.quit();
    }
}
