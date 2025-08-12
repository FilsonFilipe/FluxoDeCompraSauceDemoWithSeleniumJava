package org.example.Locators;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePageLocators {
    @FindBy(xpath="//div[text()='Sauce Labs Backpack']")
    public WebElement produto1;
    @FindBy(id="add-to-cart-sauce-labs-backpack")
    public WebElement addp1;
    @FindBy(xpath="//div[text()='Sauce Labs Bike Light']")
    public WebElement produto2;
    @FindBy(id="add-to-cart-sauce-labs-bike-light")
    public WebElement addp2;
    @FindBy(className = "shopping_cart_link")
    public WebElement carrinhodeCompra;
    @FindBy(id = "react-burger-menu-btn")
    public WebElement menu;
    @FindBy(id = "logout_sidebar_link")
    public WebElement logout;
}
