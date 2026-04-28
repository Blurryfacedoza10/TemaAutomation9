package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void openApp() {
        driver.get("https://practicesoftwaretesting.com/");
    }

    public pages.ProductPage clickOnProduct(String productName) {
        // Pe acest site, titlurile produselor sunt, de obicei, în tag-uri de tip <h5> cu clasa "card-title"
        By productLocator = By.xpath("//h5[contains(text(), '" + productName + "')]");
        click(productLocator);

        return new ProductPage(driver);
    }
}