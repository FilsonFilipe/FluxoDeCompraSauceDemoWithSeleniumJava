package org.example.Pages;

import org.example.Locators.CheckoutStepTwoLocator;
import org.example.Utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CheckoutStepTwoPage {
    WebDriver driver;
    CheckoutStepTwoLocator checkoutFinishLocator;
    public CheckoutStepTwoPage(WebDriver driver){
        this.driver = driver;
        checkoutFinishLocator = new CheckoutStepTwoLocator();
        PageFactory.initElements(driver, checkoutFinishLocator);
    }
    public  void confirmar_dados(){
        Assert.assertEquals("Sauce Labs Backpack" , checkoutFinishLocator.produto1.getText());
        Assert.assertEquals("$29.99" , checkoutFinishLocator.precoproduto1.getText());
        Assert.assertEquals("Sauce Labs Bike Light" , checkoutFinishLocator.produto2.getText());
        Assert.assertEquals("$9.99" , checkoutFinishLocator.precoproduto2.getText());
        Assert.assertEquals("Total: $43.18" , checkoutFinishLocator.precoTotal.getText());
        System.out.println("PRODUTOS SELECIONADOS"+
                "\n"+
        "PRODUTO 1 : " +checkoutFinishLocator.produto1.getText()+
                "\n"+
                "PREÇO : " +checkoutFinishLocator.precoproduto1.getText()+
                        "\n"+
                        "PRODUTO 2 : " +checkoutFinishLocator.produto2.getText()+
                                "\n"+
                        "PREÇO : " +checkoutFinishLocator.precoproduto2.getText()+
                "\n"+checkoutFinishLocator.precoTotal.getText()

                );
    }
    public void clicar_em_finish() throws InterruptedException {
        SeleniumUtils.scroll_element(driver , "finish");
        SeleniumUtils.esperar_elementos(driver, checkoutFinishLocator.finish);
    }
}
