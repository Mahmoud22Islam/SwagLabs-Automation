package Pages;

import Utilites.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
    private final WebDriver driver;
    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.xpath("//input[@value='CONTINUE']");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public CheckoutPage fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        Utility.sendData(driver, firstNameField, firstName);
        Utility.sendData(driver, lastNameField, lastName);
        Utility.sendData(driver, postalCodeField, postalCode);
        return this;
    }

    public OverviewPage continueToNextStep() {
        Utility.clickingOnElement(driver, continueButton);
        return new OverviewPage(driver);
    }

}
