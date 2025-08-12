package org.example.Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutStepOneLocators {
   @FindBy(className = "title")
   public WebElement CheckoutTitle;
   @FindBy(id="first-name")
    public WebElement first_name;
   @FindBy(id="last-name")
    public WebElement last_name;
   @FindBy(id = "postal-code")
    public WebElement codigoPostal;
   @FindBy(id="continue")
    public WebElement continuar;
}
