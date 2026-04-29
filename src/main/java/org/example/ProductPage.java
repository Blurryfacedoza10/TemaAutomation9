package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.CartPage;

public class ProductPage extends pages.BasePage {


    private By productNameLabel = By.cssSelector("[data-test='product-name']");
    private By productPriceLabel = By.cssSelector("[data-test='unit-price']");
    private By addToCartButton = By.cssSelector("[data-test='add-to-cart']");
    private By cartIcon = By.cssSelector("[data-test='nav-cart']");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getProductName() {
        return getText(productNameLabel);
    }

    public double getProductPrice() {
        String priceText = getText(productPriceLabel);

        priceText = priceText.replaceAll("[^0-9.]", "");
        return Double.parseDouble(priceText);
    }

    public void addToCart() {
        click(addToCartButton);
    }

    public pages.CartPage goToCart() {
        click(cartIcon);
        return new CartPage(driver);
    }
}