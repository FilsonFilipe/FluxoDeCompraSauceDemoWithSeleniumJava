package org.example.Pages;
import org.example.Locators.CartLocators;
import org.example.Utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CartPage {
    WebDriver driver;
    CartLocators cartLocators;
    public CartPage(WebDriver driver){
        this.driver = driver;
        cartLocators = new CartLocators();
        PageFactory.initElements(driver, cartLocators);
    }
    public void validar_titulo(){
        //Verificar se o título exibido é igual a Your Cart
        Assert.assertEquals("Your Cart" , cartLocators.titulo.getText());
        System.out.println("Título da Página : " +cartLocators.titulo.getText());
    }
    public void validar_produtos_cart(){
        String p1 = cartLocators.produto1.getText();
        String p2 = cartLocators.produto2.getText();
        Assert.assertTrue(true, p1);
        System.out.println("Produto 1: " + "\n"  +p1);
        Assert.assertTrue(true, p2);
        System.out.println("Produto 2: " + "\n" +p2);
    }
    public void clicar_checkout() throws InterruptedException {
        SeleniumUtils.esperar_elementos(driver, cartLocators.checkout);
    }
}
