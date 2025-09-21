package Pages;

import Utilites.LogsUtils;
import Utilites.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.Set;

public class LandingPage {
    private final WebDriver driver;
    By products = By.xpath("(//button[@class])");
    List<WebElement> productList;

    By addedItems = By.xpath("//button[@class='btn_secondary' and @name='remove']");
    List<WebElement> addedItemsList;

    By itemsInCart = By.xpath("//span[@class='shopping_cart_badge']");
    By cartIcon = By.xpath("//*[@data-icon='shopping-cart']");
    By listOFPrices = By.xpath("//button[text()='REMOVE']/preceding-sibling::div[@class='inventory_item_price']");
    double totalPrice = 0.0;

    public LandingPage(WebDriver driver) {
        this.driver = driver;
    }

    public int getItemsInCart() {
        try {
            Utility.generalWait(driver).until(d -> d.findElement(itemsInCart).isDisplayed());
            String itemsCount = Utility.getText(driver, itemsInCart);
            return Integer.parseInt(itemsCount);
        } catch (Exception e) {
            LogsUtils.error(e.getMessage());
        }
        return 0; // Return 0 if no items in cart or if an error occurs
    }

    /**
     * This method adds all items from the product list to the cart.
     * It iterates through each product and clicks the "Add to Cart" button.
     */
    public LandingPage addAllItemsToCart() {
        productList = driver.findElements(products);
        for (int i = 1; i <= productList.size(); i++) {
            By addToCartButton = By.xpath("(//button[@class])[position()=" + i + "]");
            Utility.clickingOnElement(driver, addToCartButton);
            System.out.println("Item " + i + " added to cart.");
        }

        System.out.println("All items added to cart. Total items: " + productList.size());

        return this;

    }

    public LandingPage addRandomItemsToCart(int numberNeeded, int totalNumber) {
        Set<Integer> randomNumbers = Utility.generateUniqueRandomNumbers(numberNeeded, totalNumber);
        for (Integer random : randomNumbers) {
            By addToCartButton = By.xpath("(//button[@class])[position()=" + random + "]");
            Utility.clickingOnElement(driver, addToCartButton);
            System.out.println("Item " + random + " added to cart.");
        }
        return this;
    }

    public CartPage navigateToCart() {
        By cartIcon = By.id("shopping_cart_container");
        Utility.clickingOnElement(driver, cartIcon);
        return new CartPage(driver);
    }

    public boolean verifyAddedItemsToCart() {
        addedItemsList = driver.findElements(addedItems);
        int expectedItemsCount = addedItemsList.size();
        int actualItemsCount = getItemsInCart();

        return expectedItemsCount == actualItemsCount;
    }

    public String getTotalPriceOfSelectedProducts() {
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

}
