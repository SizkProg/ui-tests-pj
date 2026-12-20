package tests.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;
import pages.web.BookPage;
import pages.web.CatalogPage;
import utils.Config;

import static org.testng.Assert.*;

public class CatalogTest {
    private WebDriver driver;
    private CatalogPage catalog;

    @BeforeClass(groups = "web")
    public void startBrowser() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.parseBoolean(Config.get("headless"))) {
            options.addArguments("--headless=new", "--window-size=1440,1000");
        }
        driver = new ChromeDriver(options);
        catalog = new CatalogPage(driver);
    }

    @BeforeMethod(groups = "web")
    public void openCatalog() {
        catalog.open();
    }

    @Test(groups = "web")
    public void catalogShowsTwentyBooks() {
        assertEquals(catalog.title(), "All products");
        assertEquals(catalog.bookCount(), 20);
    }

    @DataProvider
    public Object[][] categories() {
        return new Object[][] {
                {"Travel", "It's Only the Himalayas"},
                {"Mystery", "Sharp Objects"},
                {"Poetry", "A Light in the Attic"}
        };
    }

    @Test(groups = "web", dataProvider = "categories")
    public void categoryShowsExpectedBook(String name, String expectedBook) {
        catalog.selectCategory(name);
        assertEquals(catalog.title(), name);
        assertEquals(catalog.firstBookTitle(), expectedBook);
    }

    @Test(groups = "web")
    public void bookDetailsMatchCatalog() {
        String title = catalog.firstBookTitle();
        String price = catalog.firstBookPrice();
        BookPage book = catalog.openFirstBook();

        assertEquals(book.title(), title);
        assertEquals(book.price(), price);
    }

    @Test(groups = "web")
    public void nextPageAndBack() {
        String firstBook = catalog.firstBookTitle();
        catalog.nextPage();
        assertEquals(catalog.pageNumber(), "Page 2 of 50");
        assertNotEquals(catalog.firstBookTitle(), firstBook);

        catalog.previousPage();
        assertEquals(catalog.pageNumber(), "Page 1 of 50");
        assertEquals(catalog.firstBookTitle(), firstBook);
    }

    @Test(groups = "web")
    public void breadcrumbReturnsToCategory() {
        catalog.selectCategory("Travel");
        BookPage book = catalog.openFirstBook();
        book.returnToCategory();

        assertEquals(catalog.title(), "Travel");
        assertEquals(catalog.bookCount(), 11);
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
