package pages;

import org.openqa.selenium.support.ui.ExpectedConditions;
import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private final By searchInput = By.name("search");

    private final By privacyPolicyButton = By.className("uss_privacy_policy_button");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void searchProduct(String productName) {
        click(searchInput);
        driver.findElement(searchInput).clear();
        type(searchInput, productName);
        driver.findElement(searchInput).sendKeys(
                org.openqa.selenium.Keys.ENTER
        );
    }

    public void acceptPrivacyPolicy() {
        click(privacyPolicyButton);

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        By.className("uss_privacy_policy_wrap")
                )
        );
    }

}
