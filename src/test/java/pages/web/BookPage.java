package pages.web;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class BookPage {
    private final WebDriverWait wait;
    private final By heading = By.cssSelector(".product_main h1");
    private final By price = By.cssSelector(".product_main .price_color");
    private final By category = By.cssSelector(".breadcrumb li:nth-last-child(2) a");

    public BookPage(WebDriver driver) {
        wait = new WebDriverWait(driver, Config.timeout());
    }

    public String title() {
        return wait.until(visibilityOfElementLocated(heading)).getText();
    }

    public String price() {
        return wait.until(visibilityOfElementLocated(price)).getText();
    }

    public void returnToCategory() {
        wait.until(elementToBeClickable(category)).click();
    }
}
