package org.example.Pages;
import org.example.Locators.LoginLocators;
import org.example.Utils.SeleniumUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class LoginPage {
    WebDriver driver;
    LoginLocators loginLocators;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        loginLocators = new LoginLocators();
        PageFactory.initElements(driver, loginLocators);
    }
    public void validarTitulo(){
        String titulo = loginLocators.loginTitle.getText();
        Assert.assertEquals(titulo, "Swag Labs");
    }
    public void preencherUsuario(String usuario) throws InterruptedException {
        SeleniumUtils.esperar_elementos(driver, loginLocators.username);
        loginLocators.username.sendKeys(usuario);
        System.out.println("Usuário preenchido :  " + usuario);
    }
    public void inserirSenha(String senha) throws InterruptedException {
        SeleniumUtils.esperar_elementos(driver, loginLocators.password);
        loginLocators.password.sendKeys(senha);
        System.out.println("Senha Inserida : " +senha);
    }
    public void fazer_login() throws InterruptedException {
        SeleniumUtils.esperar_elementos(driver, loginLocators.loginButton);
    }
}

