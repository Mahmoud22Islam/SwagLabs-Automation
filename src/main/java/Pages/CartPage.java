package Pages;

import Utilites.DataUtils;
import Utilites.LogsUtils;
import Utilites.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.IOException;
import java.util.List;

public class CartPage {
    private final WebDriver driver;
    private final By checkoutButton = By.xpath("//a[text()='CHECKOUT']");

    By listOFPrices = By.xpath("//button[text()='REMOVE']/preceding-sibling::div[@class='inventory_item_price']");
    double totalPrice = 0.0;

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean verifyUserInCartPage() throws IOException {
        String expectedUrl = DataUtils.getPropertyValue("environment", "CART_URL");
        Utility.generalWait(driver)
                .until(ExpectedConditions.urlToBe(expectedUrl));
        String actualUrl = driver.getCurrentUrl();
        return actualUrl.equals(expectedUrl);
    }

    public String getTotalPrice() {
        try {
            List<WebElement> priceList = driver.findElements(listOFPrices);
            for (int i = 1; i < priceList.size(); i++) {
                By priceLocator = By.xpath("(//button[text()='REMOVE']/preceding-sibling::div[@class='inventory_item_price'])[" + (i) + "]");
                String priceText = Utility.getText(driver, priceLocator);
                totalPrice += Double.parseDouble(priceText.replace("$", ""));
            }
            return "Total Price: " + totalPrice + "$";
        } catch (Exception e) {
            LogsUtils.error(e.getMessage());
            return "0";
        }
    }

    public boolean compareTotalPrice() {
        return getTotalPrice().equals(new LandingPage(driver).getTotalPriceOfSelectedProducts());
    }

    public CheckoutPage proceedToCheckoutPage() {
        Utility.clickingOnElement(driver, checkoutButton);
        return new CheckoutPage(driver);
    }
}
