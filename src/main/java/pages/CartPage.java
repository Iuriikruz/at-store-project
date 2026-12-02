package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {

    private final By productTitle = By.cssSelector("div.uss_title a[title^='Перейти к позиции']");
    private final By productPrice = By.cssSelector("span[id^='basket_item_price_']");
    private final By removeProductButton = By.cssSelector("a.del_basket_item");
    private final By emptyCartMessage = By.xpath("//p[text()='Ваша корзина пуста']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getProductTitle() {
        return getText(productTitle);
    }

    public String getProductPrice() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productPrice)).getAttribute("rel");
    }

    public void removeProduct() {
        wait.until(ExpectedConditions.elementToBeClickable(removeProductButton))
                .click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(productTitle));
    }

    public boolean isCartEmpty() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)).isDisplayed();
    }
}