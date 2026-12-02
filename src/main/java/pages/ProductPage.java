package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage extends BasePage {

    private final By productTitle = By.tagName("h1");
    private final By productPrice = By.className("price_class");
    private final By addToCartButton = By.cssSelector("a.add_to_cart");
    private final By cartLink = By.cssSelector("a.basket-link");

    public ProductPage(WebDriver driver) {
        super(driver);
    }

    public String getProductTitle() {
        return getText(productTitle);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }

    public void addToCart() {
        click(addToCartButton);
    }

    public void openCart() {
        click(cartLink);
    }

}
