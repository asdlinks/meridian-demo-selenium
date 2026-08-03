package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import support.Config;

public class SearchPage extends BasePage {

    private final By searchInput = By.cssSelector("input#searchInput");
    private final By submitButton = By.cssSelector("button[type='submit']");
    private final By firstHeading = By.cssSelector("h1#firstHeading");
    private final By languageLinks = By.cssSelector("a.link-box");

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    public void open() {
        driver.get(Config.baseUrl());
    }

    public void searchFor(String term) {
        waitFor(searchInput).sendKeys(term);
        waitForClickable(submitButton).click();
    }

    public String getArticleHeadingText() {
        return waitFor(firstHeading).getText().trim();
    }

    public java.util.List<org.openqa.selenium.WebElement> getLanguageLinks() {
        wait.until(org.openqa.selenium.support.ui.ExpectedConditions
                .presenceOfAllElementsLocatedBy(languageLinks));
        return driver.findElements(languageLinks);
    }
}
