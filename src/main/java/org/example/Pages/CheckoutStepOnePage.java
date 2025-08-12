package org.example.Pages;

import org.example.Locators.CheckoutStepOneLocators;
import org.example.Utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class CheckoutStepOnePage {
    WebDriver driver;
    CheckoutStepOneLocators checkoutStepOneLocators;
    public CheckoutStepOnePage(WebDriver driver){
        this.driver = driver;
        checkoutStepOneLocators = new CheckoutStepOneLocators();
        PageFactory.initElements(driver, checkoutStepOneLocators);
    }
    public void preencher_formulario(String nome , String sobrenome , String codigo) throws InterruptedException {
        //SeleniumUtils.lidarComAlertAleatorio(driver);
        SeleniumUtils.esperar_elementos(driver, checkoutStepOneLocators.first_name);
        SeleniumUtils.lidarComAlertAleatorio(driver);
        checkoutStepOneLocators.first_name.sendKeys(nome);
        //SeleniumUtils.lidarComAlertAleatorio(driver);
        SeleniumUtils.esperar_elementos(driver,checkoutStepOneLocators.last_name);
        //SeleniumUtils.lidarComAlertAleatorio(driver);
        checkoutStepOneLocators.last_name.sendKeys(sobrenome);
        //SeleniumUtils.lidarComAlertAleatorio(driver);
        SeleniumUtils.esperar_elementos(driver,checkoutStepOneLocators.codigoPostal);
        //SeleniumUtils.lidarComAlertAleatorio(driver);
        checkoutStepOneLocators.codigoPostal.sendKeys(codigo);
        //SeleniumUtils.lidarComAlertAleatorio(driver);
        System.out.println("DADOS INSERIDOS "+ "\n" + "NOME : " +nome
                +"\n"
        +"SOBRENOME : " +sobrenome+
                "\n"+
                "CÓDIGO POSTAL : " +codigo);
        SeleniumUtils.esperar_elementos(driver, checkoutStepOneLocators.continuar);
    }
}
