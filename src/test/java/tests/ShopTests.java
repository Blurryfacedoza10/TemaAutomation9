package tests;

import org.example.HomePage;
import org.example.ProductPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.CartPage;


import java.time.Duration;

public class ShopTests {

    private WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @Test
    public void testAdaugareProdusInCos() {

        String targetProduct = "Pliers";
        HomePage homePage = new HomePage(driver);
        homePage.openApp();
        ProductPage productPage = homePage.clickOnProduct(targetProduct);
        String actualProductName = productPage.getProductName();
        productPage.addToCart();
        CartPage cartPage = productPage.goToCart();
        boolean isPresent = cartPage.isProductInCart(actualProductName);
        Assert.assertTrue(isPresent, "Eroare: Produsul '" + actualProductName + "' nu a fost găsit în coș!");
    }

    @Test
    public void testVerificareDetaliiProdus() {
        String targetProduct = "Pliers";
        HomePage homePage = new HomePage(driver);
        homePage.openApp();
        ProductPage productPage = homePage.clickOnProduct(targetProduct);
        String productName = productPage.getProductName();
        Assert.assertFalse(productName.trim().isEmpty(), "Eroare: Numele produsului este complet gol!");
        double productPrice = productPage.getProductPrice();
        Assert.assertTrue(productPrice > 0, "Eroare: Prețul produsului este 0 sau negativ. Preț găsit: " + productPrice);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}