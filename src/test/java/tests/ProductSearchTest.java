package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import pages.CartPage;
import pages.HomePage;
import pages.SearchResultsPage;
import pages.ProductPage;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class ProductSearchTest extends BaseTest {

    @Test
    public void searchAndOpenProduct() {

        HomePage homePage = new HomePage(driver);

        homePage.searchProduct("iPhone");

        homePage.acceptPrivacyPolicy();

        SearchResultsPage searchResultsPage =
                new SearchResultsPage(driver);

        searchResultsPage.openFirstProduct();

        ProductPage productPage = new ProductPage(driver);

        String title = productPage.getProductTitle();
        String price = productPage.getProductPrice();

        assertThat(title).isNotEmpty();
        assertThat(price).isNotEmpty();

        productPage.addToCart();
        productPage.openCart();

        CartPage cartPage = new CartPage(driver);

        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Cart page text: " + driver.findElement(By.tagName("body")).getText());

        String cartTitle = cartPage.getProductTitle();

        System.out.println("Cart product: " + cartTitle);

        assertThat(cartTitle).isEqualTo(title);

        String cartPrice = cartPage.getProductPrice();

        System.out.println("Cart price: " + cartPrice);

        String productPriceNumber = price.replaceAll("[^0-9]", "");
        String cartPriceNumber = cartPrice.replaceAll("[^0-9]", "");

        assertThat(cartPriceNumber).isEqualTo(productPriceNumber);

        System.out.println("Prices match: " + cartPriceNumber);

        System.out.println("Product: " + title);
        System.out.println("Price: " + price);

        cartPage.removeProduct();

        assertThat(cartPage.isCartEmpty()).isTrue();

        System.out.println("Cart is empty: " + cartPage.isCartEmpty());

    }
}
