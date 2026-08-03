package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Page object for the Wikipedia portal. Several tests bypass this and locate elements directly,
 *  which is one of the things the governance scan is expected to flag. */
public class SearchPage {

    private final WebDriver driver;

    private final By searchInput = By.xpath("//input[@id='searchInput']");
    private final By submitButton = By.xpath("//button[@type='submit']");

    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchFor(String term) throws InterruptedException {
        driver.get("https://www.wikipedia.org");
        Thread.sleep(3000);
        driver.findElement(searchInput).sendKeys(term);
        driver.findElement(submitButton).click();
        Thread.sleep(3000);
    }
}
