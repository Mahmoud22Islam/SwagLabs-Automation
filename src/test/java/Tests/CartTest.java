package Tests;

import Listeners.IInvokedMethodListenerClass;
import Listeners.ITestResultListenerClass;
import Pages.CartPage;
import Pages.LandingPage;
import Pages.LoginPage;
import Utilites.DataUtils;
import Utilites.LogsUtils;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.io.IOException;
import java.time.Duration;

import static DriverFactory.DriverFactory.getDriver;
import static DriverFactory.DriverFactory.setupDriver;

@Listeners({IInvokedMethodListenerClass.class, ITestResultListenerClass.class})

public class CartTest {

    private final String USERNAME = DataUtils.getJsonData("validLogin", "username");
    private final String PASSWORD = DataUtils.getJsonData("validLogin", "password");


    @BeforeMethod
    public void setup() throws IOException {
        setupDriver(DataUtils.getPropertyValue("environment", "Browser"));
        LogsUtils.info("Starting the browser: " + DataUtils.getPropertyValue("environment", "Browser"));
        getDriver().get(DataUtils.getPropertyValue("environment", "BASE_URL"));
        LogsUtils.info("Navigating to the base URL: " + DataUtils.getPropertyValue("environment", "BASE_URL"));
        getDriver().manage().window().maximize();
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void verifyTotalPriceInCart() throws IOException {
        new LoginPage(getDriver())
                .login(USERNAME, PASSWORD)
                .addRandomItemsToCart(3, 6)
                .navigateToCart();
        LogsUtils.info("Total price of selected products: " + new LandingPage(getDriver()).getTotalPriceOfSelectedProducts());
        LogsUtils.info("Navigating to the cart page.");
        
        LogsUtils.info("Total price displayed in the cart: " + new CartPage(getDriver()).getTotalPrice());
        Assert.assertTrue(
                new CartPage(getDriver()).compareTotalPrice());
        LogsUtils.info("Total price in the cart matches the total price of selected products.");
    }


    @AfterMethod
    public void tearDown() {
        if (getDriver() != null) {
            getDriver().quit();
            LogsUtils.info("Browser closed successfully.");
        } else {
            LogsUtils.warn("No browser instance found to close.");
        }
    }
}
