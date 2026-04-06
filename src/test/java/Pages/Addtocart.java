package Pages;

import com.microsoft.playwright.Page;

public class Addtocart {

    private Page page;

    public Addtocart(Page page) {
        this.page = page;
    }

    // Locators
    private String addToCartBtn = "#add-to-cart-sauce-labs-backpack";
    private String cartIcon = ".shopping_cart_link";

    // Actions
    public void addProductToCart() {
        page.click(addToCartBtn);
    }

    public void goToCart() {
        page.click(cartIcon);
    }
}