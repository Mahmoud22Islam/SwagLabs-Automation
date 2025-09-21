package Tests;

import Listeners.IInvokedMethodListenerClass;
import Listeners.ITestResultListenerClass;
import Pages.LoginPage;
import Utilites.DataUtils;
import Utilites.LogsUtils;
import Utilites.Utility;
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

public class CheckoutTest {
    private final String USERNAME = DataUtils.getJsonData("validLogin", "username");
    private final String PASSWORD = DataUtils.getJsonData("validLogin", "password");
    private final String FIRST_NAME = DataUtils.getJsonData("CheckoutData", "first_name");
    private final String LAST_NAME = DataUtils.getJsonData("CheckoutData", "last_name");
    private final String POSTAL_CODE = DataUtils.getJsonData("CheckoutData", "postal_code");

    public CheckoutTest() throws IOException {
    }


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
    public void completeCheckoutProcess() throws IOException {
        new LoginPage(getDriver())
                .login(USERNAME, PASSWORD)
                .addRandomItemsToCart(3, 6)
                .navigateToCart()
                .proceedToCheckoutPage()
                .fillCheckoutInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE)
                .continueToNextStep();
        Assert.assertTrue(
                Utility.verifyUserInURL(getDriver(), DataUtils.getPropertyValue("environment", "OVERVIEW_URL"))
        );
        LogsUtils.info("Checkout process completed successfully and navigated to the overview page.");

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
