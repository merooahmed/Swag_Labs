package com.swaglabs.pages.components;

import com.swaglabs.drivers.GUIDriver;
import com.swaglabs.utils.actions.BrowserActions;
import com.swaglabs.utils.actions.ElementActions;
import com.swaglabs.utils.dataReader.JsonReader;
import com.swaglabs.utils.logs.LogsManger;
import com.swaglabs.validations.Validation;
import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HomePage {
    private GUIDriver driver;
    private final By dropFilterList = By.className("product_sort_container");
    // private final By LtoHFilterOption = By.xpath("//option[@value='lohi']");
    //  private final By HtoLFilterOption = By.xpath("//option[@value='hilo']");
    By cartBadge = By.className("shopping_cart_badge");
    List<String> expectedProductNames = List.of("Sauce Labs Backpack", "Sauce Labs Bike Light");

    private final By productTitleInCart = By.className("inventory_item_name");

    private final By sideBar = By.id("react-burger-menu-btn");
    private List<Double> pricesBeforeFilter;

    private List<Double> pricesAfterFilter;
    private List<String> productsNameBeforeFilter;
    private List<String> productNamesAfterFilter;


    public HomePage(GUIDriver driver) {
        this.driver = driver;
    }

    //dynamic locators
    private By productTitle(String productName) {
        return By.xpath("//*[text()='" + productName + "']");

    }

    private By productPrice(String productName) {
        return By.xpath("//*[text()='" + productName + "']/ancestor::div[@class='inventory_item']//div[@class='inventory_item_price']");
    }

    private By addToCartButton(String productName) {
        return By.xpath("//*[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button");
    }

    public List<Double> getProductPrices() {

        return driver.element().findElements(By.className("inventory_item_price"))
                .stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "")))
                .toList();
    }

    public List<String> getProductNames() {


        return driver.element()
                .findElements(By.className("inventory_item_name"))
                .stream()
                .map(element -> element.getText())
                .toList();

    }


    private String getBadgeValue() {
        return driver.element().getText(cartBadge);
    }


    @Step("Filter products by price: {filterType}")
    public HomePage filterProductsByPrice(String filterType) {
        pricesBeforeFilter = getProductPrices();
        driver.element().select(dropFilterList, filterType);
        pricesAfterFilter = getProductPrices();
        return this;
    }

    @Step("Filter products Alphabetically: {filterType}")
    public HomePage filterProductsAlphabetically(String filterType) {
        productsNameBeforeFilter = getProductNames();
        driver.element().select(dropFilterList, filterType);
        productNamesAfterFilter = getProductNames();
        return this;
    }


    @Step("Verify filter based on price is applied successfully")
    public HomePage verifyFilterAppliedSuccessfully(String filterType) {
        List<Double> expectedSorted = new ArrayList<>(pricesAfterFilter);

        if (filterType.equals("lohi")) {
            Collections.sort(expectedSorted);
        } else if (filterType.equals("hilo")) {
            expectedSorted.sort(Collections.reverseOrder());
        }

        driver.verification().assertTwoListsEqual(
                pricesAfterFilter,
                expectedSorted,
                "Prices are NOT sorted correctly!"
        );

        return this;
    }

    @Step("Verify filter based on Alpahabetic order applied successfully")
    public HomePage verifyFilterAlphabeticallySuccessfully(String filterType) {
        List<String> expectedSorted = new ArrayList<>(productNamesAfterFilter);

        if (filterType.equals("az")) {
            Collections.sort(expectedSorted);
        } else if (filterType.equals("za")) {
            expectedSorted.sort(Collections.reverseOrder());
        }

        driver.verification().assertTwoProductsNames(
                productNamesAfterFilter,
                expectedSorted,
                "Products are NOT sorted correctly!"
        );

        return this;
    }


    @Step("add products to cart")
    public HomePage addProductsToCart() {
        for (String productName : expectedProductNames) {
            driver.element().click(addToCartButton(productName));
            handleChromePopup();
        }
        return this;
    }

    @Step("verify that cart badge is displayed with correct count")
    public HomePage verifyCartBadgeCount(int expectedCount) {
        String actualBadgeValue = getBadgeValue();
        driver.validation().assertEquals(actualBadgeValue, String.valueOf(expectedCount), "Cart badge count mismatch: expected " + expectedCount + " but got " + actualBadgeValue);
        return this;
    }

    @Step("verify that the products added to cart appear in cart page")
    public HomePage verifyProductsInCart() {

        navigateToCartPage();
        //reason for this is popup so don't needed
        // ElementActions elementActions = new ElementActions(driver.get());
        // elementActions.waitForPageTitle("Your Cart");
        List<String> actualProductNames = driver.element().findElements(productTitleInCart)
                .stream()
                .map(e -> e.getText())
                .toList();

        driver.validation().assertProductsInCart(
                actualProductNames,
                expectedProductNames,
                "Products in cart do NOT match expected products!"
        );

        return this;
    }

    //helper for closing popup
    public HomePage handleChromePopup() {
        try {
            Robot robot = new Robot();

            robot.delay(2000); // استني popup يظهر

            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);

        } catch (Exception e) {
            System.out.println("No Chrome popup appeared");
        }
        return this;
    }

    @Step("Navigated to cart Page")
    public CartPage navigateToCartPage() {
        driver.element().click(By.id("shopping_cart_container"));

        LogsManger.info("Clicked on shopping cart icon to navigate to cart page");
        return new CartPage(driver);
    }


    @Step("Reset App State")
    public HomePage resetAppState() {
        NavigationBarComponent navigationBarComponent = new NavigationBarComponent(driver);
        navigationBarComponent.openMenu().ResetAppState().closeMenu();
        return this;
    }


    @Step("log out successfully")
    public LoginPage logout() {
        NavigationBarComponent navigationBarComponent = new NavigationBarComponent(driver);
        navigationBarComponent.openMenu().Logout();
        return new LoginPage(driver);
    }


    @Step("verify items are removed from cart")
    public HomePage verifyItemsRemovedFromCart() {
        driver.validation().assertFalse(isElementPresent(cartBadge), "Cart badge is still present, items were not removed from cart!");
        return this;
    }

    @Step("verify remove button changed to add to cart button")
    public HomePage verifyButtonState() {
        for (String productName : expectedProductNames) {

            By buttonLocator = By.xpath(
                    "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button"
            );

            String actualButtonText = driver.element().getText(buttonLocator);

            driver.validation().assertEquals(actualButtonText, "Add to cart", productName + " should display Add to cart button");

        }
        return this;
    }


    public boolean isElementPresent(By locator) {
        return !driver.get().findElements(locator).isEmpty();
    }

    public void assertAll() {
        Validation.assertAll();
    }


}

