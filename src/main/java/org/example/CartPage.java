package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class CartPage extends BasePage {

    // Locator pentru titlurile produselor afișate în tabelul din coș
    private By cartItemNames = By.cssSelector(".product-title, [data-test='product-title']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductInCart(String productName) {
        List<WebElement> itemsInCart = driver.findElements(cartItemNames);

        for (WebElement item : itemsInCart) {
            if (item.getText().contains(productName)) {
                return true;
            }
        }
        return false;
    }
}