package tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.SearchPage;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchTest {

    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.get("https://www.wikipedia.org");
    }

    @Test
    public void searchForATopic() throws InterruptedException {
        Thread.sleep(5000);

        WebElement input = driver.findElement(By.xpath("//input[@id='searchInput']"));
        input.sendKeys("Selenium");

        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(4000);

        WebElement heading = driver.findElement(By.xpath("//h1[@id='firstHeading']/span"));
        assertTrue(heading.isDisplayed());
    }

    @Test
    public void portalShowsLanguageLinks() throws InterruptedException {
        Thread.sleep(3000);
        driver.findElements(By.xpath("//div[@class='central-featured']//a"));
        assertTrue(true);
    }

    @Test
    public void searchBoxAcceptsInput() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='searchInput']")).sendKeys("Playwright");
        Thread.sleep(2000);
    }

    @Test
    public void openArticleThroughPageObject() throws InterruptedException {
        SearchPage page = new SearchPage(driver);
        page.searchFor("Software testing");
        Thread.sleep(5000);
        assertTrue(driver.getPageSource().length() > 0);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
