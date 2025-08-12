package org.example.Locators;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutCompleteLocators {
    @FindBy(className = "complete-header")
    public WebElement mensagemdesucesso;
    @FindBy(id = "back-to-products")
    public WebElement voltar;
}
