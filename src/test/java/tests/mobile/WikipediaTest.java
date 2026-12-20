package tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.ITestResult;
import org.testng.annotations.*;
import pages.mobile.ArticlePage;
import pages.mobile.HomePage;
import pages.mobile.SearchPage;
import utils.Config;

import java.net.MalformedURLException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.testng.Assert.*;

public class WikipediaTest {
    private AndroidDriver driver;

    @BeforeMethod(groups = "mobile")
    public void startWikipedia() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("Android")
                .setAppPackage(Config.get("appPackage"))
                .setAppActivity(Config.get("appActivity"))
                .setNoReset(true);
        options.setCapability("appium:forceAppLaunch", true);
        options.setCapability("appium:shouldTerminateApp", true);
        if (!Config.get("udid").isBlank()) {
            options.setUdid(Config.get("udid"));
        }
        driver = new AndroidDriver(URI.create(Config.get("appiumUrl")).toURL(), options);
    }

    @DataProvider
    public Object[][] cities() {
        return new Object[][] {{"Paris"}, {"London"}};
    }

    @Test(groups = "mobile", dataProvider = "cities")
    public void searchFindsCity(String city) {
        SearchPage search = new HomePage(driver).openSearch();
        search.searchFor(city);
        assertEquals(search.firstResult(), city);
    }

    @Test(groups = "mobile")
    public void clearButtonRemovesQuery() {
        SearchPage search = new HomePage(driver).openSearch();
        search.searchFor("Berlin");
        assertEquals(search.firstResult(), "Berlin");
        search.clearQuery();
        assertFalse(search.queryText().contains("Berlin"), "В строке остался запрос");
    }

    @Test(groups = "mobile")
    public void openedArticleHasCorrectTitle() {
        SearchPage search = new HomePage(driver).openSearch();
        search.searchFor("London");
        ArticlePage article = search.openFirstResult();
        assertEquals(article.title(), "London");
    }

    @AfterMethod(alwaysRun = true)
    public void closeWikipedia(ITestResult result) throws Exception {
        if (driver != null) {
            try {
                if (!result.isSuccess() && "true".equals(System.getenv("GITHUB_ACTIONS"))) {
                    Files.writeString(Path.of("target", result.getName() + ".xml"), driver.getPageSource());
                }
            } finally {
                driver.quit();
                driver = null;
            }
        }
    }
}
