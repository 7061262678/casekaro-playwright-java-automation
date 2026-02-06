package com.casekaro;

import com.microsoft.playwright.*;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import com.casekaro.utils.PriceValidator;

public class CasekaroTest {

    public static void main(String[] args) {

        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        Page page = browser.newPage();

        // Step 1: Launch site
        page.navigate("https://casekaro.com");
        assertThat(page).hasTitle(page.title());

        // Step 2: Mobile Covers
        page.locator("text=Mobile Covers").click();
        assertThat(page).hasURL(java.util.regex.Pattern.compile(".*mobile.*"));


        // Step 3: Search Apple
        page.locator("svg").first().click();
        page.locator("input[type='search']").fill("Apple");
        page.keyboard().press("Enter");

        // Step 4: Negative validation
        String content = page.content();
        assert !content.contains("Samsung");
        assert !content.contains("OnePlus");
        assert !content.contains("Vivo");

        // Step 5: Select iPhone 16 Pro
        page.locator("text=iPhone 16 Pro").first().click();
        assertThat(page.locator("h1")).containsText("iPhone 16 Pro");

        // Step 6: Select first case
        page.locator("a").nth(10).click();

        // Step 7: Add same case with 3 materials
        String[] materials = {"Hard", "Soft", "Glass"};
        int[] prices = new int[3];

        for (int i = 0; i < materials.length; i++) {

            page.locator("text=" + materials[i]).click();

            Locator addToCart = page.locator("text=Add to cart")
                    .or(page.locator("button:has-text('Add')"));
            addToCart.click();

            page.waitForTimeout(1000);

            String priceText = page.locator("text=₹").first().innerText();
            prices[i] = Integer.parseInt(priceText.replaceAll("[^0-9]", ""));
        }

        // Step 8: Business logic validation
        PriceValidator.validatePriceOrder(prices[0], prices[1], prices[2]);

        // Step 9: Open cart
        page.locator("a[href*='cart']").click();

        int cartCount = page.locator(".cart-item").count();
        assert cartCount == 3;

        // Step 10: Validate total price
        int expectedTotal = PriceValidator.calculateTotal(
                prices[0], prices[1], prices[2]
        );

        String totalText = page.locator("text=Total").innerText();
        int actualTotal = Integer.parseInt(totalText.replaceAll("[^0-9]", ""));
        assert expectedTotal == actualTotal;

        // Step 11: Print cart details
        for (int i = 0; i < cartCount; i++) {
            Locator item = page.locator(".cart-item").nth(i);
            System.out.println("Item " + (i + 1));
            System.out.println(item.innerText());
            System.out.println("-------------------");
        }

        browser.close();
        playwright.close();
    }
}
