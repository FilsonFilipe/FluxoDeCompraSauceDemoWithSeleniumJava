package org.example.Pages;
import org.example.Locators.HomePageLocators;
import org.example.Utils.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class HomePage {
    WebDriver driver;
    HomePageLocators homePageLocators;
    public HomePage(WebDriver driver){
        this.driver = driver;
        homePageLocators = new HomePageLocators();
        PageFactory.initElements(driver, homePageLocators);
    }
    public void validarProdutos(){
        String validarp1 = homePageLocators.produto1.getText();
        Assert.assertEquals(validarp1, "Sauce Labs Backpack");
        String validarp2 = homePageLocators.produto2.getText();
        Assert.assertEquals(validarp2, "Sauce Labs Bike Light");
        System.out.println("Produto 1 : " +validarp1 + "\n Produto 2 : " +validarp2);
    }
    public void  adicionar_produtos() throws InterruptedException {
        SeleniumUtils.esperar_elementos(driver, homePageLocators.addp1);
        SeleniumUtils.esperar_elementos(driver,homePageLocators.addp2);
        //Verificar o número de procutos que o carrinho apresenta
        Assert.assertEquals(homePageLocators.carrinhodeCompra.getText() , "2");
        System.out.println("Nº de Produtos Selecionados : " +homePageLocators.carrinhodeCompra.getText());
    }
    public void clicar_no_carrinho() throws InterruptedException {
        SeleniumUtils.esperar_elementos(driver,homePageLocators.carrinhodeCompra);
    }
    public void logout() throws InterruptedException {
        SeleniumUtils.esperar_elementos(driver, homePageLocators.menu);
        SeleniumUtils.esperar_elementos(driver, homePageLocators.logout);
    }
}
