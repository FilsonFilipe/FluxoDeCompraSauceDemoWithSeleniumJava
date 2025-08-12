package org.example.Pages;

import org.example.Drivers.SeleniumDriver;
import org.example.Locators.CheckoutCompleteLocators;
import org.example.Utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CheckoutCompletePage {
    WebDriver driver;
    CheckoutCompleteLocators checkoutCompleteLocators;
    public CheckoutCompletePage(WebDriver driver){
        this.driver = driver;
        checkoutCompleteLocators = new CheckoutCompleteLocators();
        PageFactory.initElements(driver , checkoutCompleteLocators);
    }
    public void validar_mensagem(){
        Assert.assertEquals(checkoutCompleteLocators.mensagemdesucesso.getText() , "Thank you for your order!");
        System.out.println(checkoutCompleteLocators.mensagemdesucesso.getText());
    }
    public  void voltar_na_homepage() throws InterruptedException {
        SeleniumUtils.esperar_elementos(driver, checkoutCompleteLocators.voltar);
    }
}
