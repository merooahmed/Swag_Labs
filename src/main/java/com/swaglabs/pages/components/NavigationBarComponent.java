package com.swaglabs.pages.components;

import com.swaglabs.drivers.GUIDriver;
import com.swaglabs.utils.dataReader.PropertyReader;
import io.qameta.allure.Step;
import org.openqa.selenium.By;

public class NavigationBarComponent {
    private GUIDriver driver;

    public NavigationBarComponent(GUIDriver driver) {
        this.driver = driver;
    }

    //locators
private final By openMenuButton=By.id("react-burger-menu-btn");
private final By shoppingCartIcon=By.className("shopping_cart_link");
private final By allItems=By.id("inventory_sidebar_link");
private final By about=By.id("about_sidebar_link");
private final By logout=By.id("logout_sidebar_link");
private final By resetAppState=By.id("reset_sidebar_link");
private  final By closeMenuButton=By.id("react-burger-cross-btn");



    //actions
@Step("Navigated to SwagLabs Home page")
    public  NavigationBarComponent AllItems(){
        driver.browser().navigateTo(PropertyReader.getProperty("homeURL"));
        return this;
    }





    public NavigationBarComponent openMenu(){
        driver.element().click(openMenuButton);
        return this;
    }
    /*
    public NavigationBarComponent AllItems(){
        driver.element().click(allItems);
        return this;
    }*/
    @Step(" navigate to about page")
    public    AboutPage  About(){
        driver.element().click(about);
        return new AboutPage(driver);
    }
    @Step("click on logout")
    public LoginPage Logout(){
        driver.element().click(logout);
        return new LoginPage(driver);
    }
    //maybe need to edit
    public NavigationBarComponent ResetAppState(){
        driver.element().click(resetAppState);
        return this;
    }
    //maybe need to edit

    public NavigationBarComponent closeMenu(){
        driver.element().click(closeMenuButton);
        return this;
}

@Step("navigate to shopping cart page")
public ShoppingCartPage navigateTOShoppingCart() {
    driver.element().click(shoppingCartIcon);
    return new ShoppingCartPage(driver);


}

    //validation
}
