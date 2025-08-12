package org.example.Locators;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CartLocators {
    @FindBy(id = "checkout")
    public WebElement checkout;
    @FindBy(xpath = "//span[@class='title']")
    public WebElement titulo;
    @FindBy(xpath = "(//div[@class='cart_item_label'])[1]")
    public WebElement produto1;
    @FindBy(xpath = "(//div[@class='cart_item_label'])[2]")
    public WebElement produto2;
}
