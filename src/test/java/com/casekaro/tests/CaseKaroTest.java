package com.casekaro.tests;

import com.microsoft.playwright.*;

public class CaseKaroTest {

    public static void main(String[] args) {
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        Page page = browser.newPage();
        page.navigate("https://casekaro.com");
        page.waitForTimeout(5000);

        browser.close();
        playwright.close();
    }
}
