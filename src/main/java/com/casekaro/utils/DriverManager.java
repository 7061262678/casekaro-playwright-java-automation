package com.casekaro.utils;

import com.microsoft.playwright.*;

public class DriverManager {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    public Page startBrowser() {

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(500)
        );

        context = browser.newContext();
        page = context.newPage();
        page.setDefaultTimeout(60000);

        return page;
    }

    public void closeBrowser() {
        browser.close();
        playwright.close();
    }
}