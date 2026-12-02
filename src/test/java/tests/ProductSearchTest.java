package tests;

import base.BaseTest;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.HomePage;
import pages.SearchResultsPage;
import pages.ProductPage;
import org.junit.jupiter.api.DisplayName;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class ProductSearchTest extends BaseTest {

    @DisplayName("Поиск товара и проверка корзины")
    @Test
    public void searchAndOpenProduct() {

        HomePage homePage = new HomePage(driver);

        homePage.searchProduct("iPhone");

        homePage.acceptPrivacyPolicy();

        SearchResultsPage searchResultsPage = new SearchResultsPage(driver);

        searchResultsPage.openFirstProduct();

        ProductPage productPage = new ProductPage(driver);

        String title = productPage.getProductTitle();
        String price = productPage.getProductPrice();

        assertThat(title).isNotEmpty();
        assertThat(price).isNotEmpty();

        productPage.addToCart();
        productPage.openCart();

        CartPage cartPage = new CartPage(driver);

        String cartTitle = cartPage.getProductTitle();

        assertThat(cartTitle).isEqualTo(title);

        String cartPrice = cartPage.getProductPrice();

        String productPriceNumber = price.replaceAll("[^0-9]", "");
        String cartPriceNumber = cartPrice.replaceAll("[^0-9]", "");

        assertThat(cartPriceNumber).isEqualTo(productPriceNumber);

        cartPage.removeProduct();

        assertThat(cartPage.isCartEmpty()).isTrue();
    }
}
