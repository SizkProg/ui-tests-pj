package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class CatalogPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By heading = By.cssSelector(".page-header h1");
    private final By books = By.cssSelector(".product_pod h3 a");
    private final By price = By.cssSelector(".product_pod .price_color");
    private final By next = By.cssSelector(".next a");
    private final By previous = By.cssSelector(".previous a");
    private final By current = By.cssSelector(".pager .current");

    public CatalogPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Config.timeout());
    }

    public void open() {
        driver.get(Config.get("baseUrl"));
    }

    public String title() {
        return wait.until(visibilityOfElementLocated(heading)).getText();
    }

    public int bookCount() {
        return wait.until(visibilityOfAllElementsLocatedBy(books)).size();
    }

    public void selectCategory(String name) {
        wait.until(elementToBeClickable(By.linkText(name))).click();
    }

    public String firstBookTitle() {
        // В каталоге длинные названия сокращаются. В title хранится полное название.
        return wait.until(visibilityOfElementLocated(books)).getDomAttribute("title");
    }

    public String firstBookPrice() {
        return wait.until(visibilityOfElementLocated(price)).getText();
    }

    public BookPage openFirstBook() {
        wait.until(elementToBeClickable(books)).click();
        return new BookPage(driver);
    }

    public void nextPage() {
        wait.until(elementToBeClickable(next)).click();
    }

    public void previousPage() {
        wait.until(elementToBeClickable(previous)).click();
    }

    public String pageNumber() {
        return wait.until(visibilityOfElementLocated(current)).getText();
    }
}
