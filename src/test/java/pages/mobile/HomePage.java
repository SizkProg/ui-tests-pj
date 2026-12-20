package pages.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Config;

import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

public class HomePage {
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    private final By skip = By.id("org.wikipedia:id/fragment_onboarding_skip_button");
    private final By closeGames = By.id("org.wikipedia:id/closeButton");
    private final By search = By.id("org.wikipedia:id/search_container");

    public HomePage(AndroidDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Config.timeout());
    }

    public SearchPage openSearch() {
        // При первых запусках поиск могут закрывать приветствие и предложение сыграть.
        wait.until(d -> {
            if (!d.findElements(skip).isEmpty()) {
                d.findElement(skip).click();
                return false;
            }
            if (!d.findElements(closeGames).isEmpty()) {
                d.findElement(closeGames).click();
                return false;
            }
            return elementToBeClickable(search).apply(d) != null;
        });
        driver.findElement(search).click();
        return new SearchPage(driver);
    }
}
