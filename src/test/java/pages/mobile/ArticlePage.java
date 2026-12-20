package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

public class ArticlePage {
    private final WebDriverWait wait;
    private final By article = By.id("org.wikipedia:id/page_web_view");

    public ArticlePage(AndroidDriver driver) {
        wait = new WebDriverWait(driver, Config.timeout());
    }

    public String title() {
        // Заголовок статьи находится внутри WebView, а не в списке результатов.
        wait.until(visibilityOfElementLocated(article));
        By heading = By.xpath("//android.webkit.WebView//*[@resource-id='firstHeading' or @heading='true'][1]");
        return wait.until(visibilityOfElementLocated(heading)).getText();
    }
}
