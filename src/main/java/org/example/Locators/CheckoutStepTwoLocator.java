package org.example.Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutStepTwoLocator {
    @FindBy(xpath = "(//div[@class='inventory_item_name'])[1]")
    public WebElement produto1;
    @FindBy(xpath = "(//div[@class='inventory_item_price'])[1]")
    public WebElement precoproduto1;
    @FindBy(xpath = "(//div[@class='inventory_item_name'])[2]")
    public WebElement produto2;
    @FindBy(xpath = "(//div[@class='inventory_item_price'])[2]")
    public WebElement precoproduto2;
    @FindBy(className = "summary_total_label")
    public WebElement precoTotal;
    @FindBy(id="finish")
    public WebElement finish;
}
