package stepdefinitions;

import com.microsoft.playwright.*;
import io.cucumber.java.en.*;
import java.util.Arrays;

public class CasekaroSteps {

    static Playwright playwright;
    static Browser browser;
    static Page page;

    @Given("I open the Casekaro website")
    public void openWebsite() {

        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setArgs(Arrays.asList("--start-maximized")));

        page = browser.newPage(new Browser.NewPageOptions()
                .setViewportSize(null));

        page.navigate("https://casekaro.com");
        page.waitForLoadState();

        System.out.println("Homepage opened");
    }

    @When("I go to Phone Cases By Model page")
    public void goToModelPage() {

        page.navigate("https://casekaro.com/pages/phone-cases-by-model");
        page.waitForLoadState();

        System.out.println("Model page opened");
    }

    @When("I search for iPhone 16 Pro")
    public void searchIphone() {

        Locator searchBox = page.locator("input[type='search']").first();
        searchBox.click();
        searchBox.fill("iphone 16 pro");
        page.keyboard().press("Enter");

        page.waitForLoadState();

        System.out.println("Search completed");
    }

    @When("I select iPhone 16 Pro product")
    public void selectProduct() {

        page.locator("a:has-text('iPhone 16 Pro')").first()
                .click(new Locator.ClickOptions().setForce(true));

        page.waitForLoadState();

        System.out.println("Product selected");
    }

    @When("I add Hard Soft and Glass cases to cart")
    public void addVariants() {

        // HARD
        page.locator("text=Hard").first()
                .click(new Locator.ClickOptions().setForce(true));
        page.locator("text=Add to cart").first().click();
        page.waitForTimeout(2000);
        page.goBack();

        // SOFT
        page.locator("text=Soft").first()
                .click(new Locator.ClickOptions().setForce(true));
        page.locator("text=Add to cart").first().click();
        page.waitForTimeout(2000);
        page.goBack();

        // GLASS
        page.locator("text=Glass").first()
                .click(new Locator.ClickOptions().setForce(true));
        page.locator("text=Add to cart").first().click();
        page.waitForTimeout(2000);

        System.out.println("All variants added");
    }

    @Then("I open cart page")
    public void openCart() {

        page.navigate("https://casekaro.com/cart");
        page.waitForLoadState();

        System.out.println("Cart page opened");
    }
}