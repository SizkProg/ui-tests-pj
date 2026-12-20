package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class SearchPage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;
    private final By input = By.id("org.wikipedia:id/search_src_text");
    private final By clear = By.id("org.wikipedia:id/search_close_btn");
    private final By results = By.id("org.wikipedia:id/search_results_list");
    private final By firstTitle = By.id("org.wikipedia:id/page_list_item_title");

    public SearchPage(AndroidDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Config.timeout());
    }

    public void searchFor(String query) {
        wait.until(elementToBeClickable(input)).sendKeys(query);
    }

    public String firstResult() {
        wait.until(visibilityOfElementLocated(results));
        return wait.until(visibilityOfElementLocated(firstTitle)).getText();
    }

    public ArticlePage openFirstResult() {
        wait.until(visibilityOfElementLocated(results));
        wait.until(elementToBeClickable(firstTitle)).click();
        return new ArticlePage(driver);
    }

    public void clearQuery() {
        wait.until(elementToBeClickable(clear)).click();
        wait.until(invisibilityOfElementLocated(results));
    }

    public String queryText() {
        return wait.until(visibilityOfElementLocated(input)).getText();
    }
}
