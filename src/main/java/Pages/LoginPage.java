package Pages;

import Utilites.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    private final WebDriver driver;
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");


    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public LandingPage login(String usernameText, String passwordText) {
        Utility.sendData(driver, username, usernameText);
        Utility.sendData(driver, password, passwordText);
        Utility.clickingOnElement(driver, loginButton);
        return new LandingPage(driver);
    }

    public void verifyLoginSuccess() {
        String expectedUrl = "https://www.saucedemo.com/v1/inventory.html";
        String actualUrl = driver.getCurrentUrl();

        if (!actualUrl.equals(expectedUrl)) {
            throw new AssertionError("Login failed. Expected URL: " + expectedUrl + ", but got: " + actualUrl);
        }

        System.out.println("Login successful. Current URL: " + actualUrl);
    }
}
