package pages;

import org.openqa.selenium.support.ui.ExpectedConditions;
import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultsPage extends BasePage {

    private final By productLinks =
            By.cssSelector("a[title='Подробное описание товара']");

    private final By privacyPolicyButton =
            By.className("uss_privacy_policy_button");

    private final By privacyPolicyWrap =
            By.className("uss_privacy_policy_wrap");

    public void acceptPrivacyPolicy() {
        click(privacyPolicyButton);

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        privacyPolicyWrap
                )
        );
    }

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public void openFirstProduct() {
        wait.until(driver ->
                driver.findElements(productLinks).size() > 0
        );

        driver.findElements(productLinks).get(0).click();
    }
}
