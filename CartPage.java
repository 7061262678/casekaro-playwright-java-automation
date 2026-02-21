package com.casekaro.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

public class CartPage {

    private Page page;

    public CartPage(Page page) {
        this.page = page;
    }

    public void openCart() {
        page.locator("a[href*='cart']").first().click();
        page.waitForLoadState();
    }

    public int getItemCount() {
        return page.locator(".cart-item").count();
    }

    public int getTotal() {
        String totalText = page.locator(".totals__total-value").innerText();
        return Integer.parseInt(totalText.replaceAll("[^0-9]", ""));
    }
}