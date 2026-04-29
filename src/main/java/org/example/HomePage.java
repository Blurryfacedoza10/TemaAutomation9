package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends pages.BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openApp() {
        driver.get("https://practicesoftwaretesting.com/");
    }

    public ProductPage clickOnProduct(String productName) {

        By productLocator = By.xpath("//h5[contains(text(), '" + productName + "')]");
        click(productLocator);

        return new ProductPage(driver);
    }
}