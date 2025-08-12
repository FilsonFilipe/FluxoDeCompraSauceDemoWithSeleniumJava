package Compra;

import Base.BaseTest;
import org.example.Pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    @Test
    public void loginValido() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.validarTitulo();
        loginPage.preencherUsuario("standard_user");
        loginPage.inserirSenha("secret_sauce");
        loginPage.fazer_login();
    }
}
