package Pages;

import Utilites.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OverviewPage {
    private final WebDriver driver;
    private final By subtotal = By.xpath("//div[contains(@class, 'subtotal')]");
    private final By tax = By.xpath("//div[contains(@class, 'tax')]");
    private final By total = By.xpath("//div[contains(@class, 'summary_total')]");
    private final By finishButton = By.xpath("//a[contains(text(), 'FINISH')]");

    public OverviewPage(WebDriver driver) {
        this.driver = driver;
    }

    public double getSubTotal() {
        String subTotalText = Utility.getText(driver, subtotal);
        return Double.parseDouble(subTotalText.replace("Item total: $", ""));
    }

    public double getTax() {
        String taxText = Utility.getText(driver, tax);
        return Double.parseDouble(taxText.replace("Tax: $", ""));
    }

    public double getTotal() {
        String totalText = Utility.getText(driver, total);
        return Double.parseDouble(totalText.replace("Total: $", ""));
    }

    public double calculateTotal() {
        return getSubTotal() + getTax();
    }

    public boolean verifyTotalAmount() {
        return getTotal() == calculateTotal();
    }

    public FinishPage finishCheckout() {
        Utility.clickingOnElement(driver, finishButton);
        return new FinishPage(driver);
    }

}

