package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class HomePage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;
    private final By skip = By.id("org.wikipedia:id/fragment_onboarding_skip_button");
    private final By search = By.id("org.wikipedia:id/search_container");

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Config.timeout());
    }

    public SearchPage openSearch() {
        // Приветствие показывается только при первом запуске приложения.
        wait.until(or(visibilityOfElementLocated(skip), visibilityOfElementLocated(search)));
        if (!driver.findElements(skip).isEmpty()) {
            driver.findElement(skip).click();
        }
        wait.until(elementToBeClickable(search)).click();
        return new SearchPage(driver);
    }
}
