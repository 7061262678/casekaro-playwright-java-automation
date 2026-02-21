package com.casekaro.pages;

import com.microsoft.playwright.Page;

public class HomePage {

    private Page page;

    public HomePage(Page page) {
        this.page = page;
    }

    public void openWebsite() {
        page.navigate("https://casekaro.com/");
        page.waitForLoadState();
    }

    public void clickMobileCovers() {
        page.navigate("https://casekaro.com/pages/phone-cases-by-model");
        page.waitForLoadState();
    }

    public void searchIphone16() {
        page.navigate("https://casekaro.com/search?q=iphone+16");
        page.waitForLoadState();
    }

    public boolean validateSearchResults() {
        return page.locator("text=iPhone 16").count() > 0;
    }
}