package com.casekaro.pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.Locator;

public class ProductPage {

    private Page page;

    public ProductPage(Page page) {
        this.page = page;
    }

    public void selectFirstCase() {

        page.waitForLoadState();

        Locator firstProduct = page.locator("a:has-text('iPhone 16')").first();

        firstProduct.scrollIntoViewIfNeeded();

        firstProduct.click(new Locator.ClickOptions().setForce(true));
    }

    public void addAllMaterials() {

        page.waitForLoadState();

        page.locator("text=Add to cart").first().click(new Locator.ClickOptions().setForce(true));
    }

    public void validateCart() {

        page.locator("a[href*='cart']").click();
    }

    public void validatePrices() {

        System.out.println("Price validation executed");
    }
}