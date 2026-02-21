package com.casekaro.runner;

import com.microsoft.playwright.*;

import java.util.Scanner;

public class CaseKaroRunner {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();

        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(800)
        );

        BrowserContext context = browser.newContext();
        Page page = context.newPage();

        page.navigate("https://casekaro.com");

        page.waitForSelector("text=iPhone");

        page.click("text=iPhone");

        page.waitForTimeout(5000);

        System.out.println("Browser is open. Perform Add to Cart manually.");
        System.out.println("Press ENTER in CMD to close browser...");

        new Scanner(System.in).nextLine();

        browser.close();
        playwright.close();
    }
}
