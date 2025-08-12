package Compra;

import Base.BaseTest;
import org.example.Locators.CheckoutStepOneLocators;
import org.example.Pages.*;
import org.example.Utils.SeleniumUtils;
import org.testng.annotations.Test;

public class FluxoCompraTest extends BaseTest {
    @Test
    public void fluxoCompletoDeCompras() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutCompletePage checkoutCompletePage = new CheckoutCompletePage(driver);
        CheckoutStepOnePage checkoutStepOnePage = new CheckoutStepOnePage(driver);
        CheckoutStepTwoPage checkoutStepTwoPage = new CheckoutStepTwoPage(driver);
        loginPage.validarTitulo();
        loginPage.preencherUsuario("standard_user");
        loginPage.inserirSenha("secret_sauce");
        loginPage.fazer_login();
        homePage.validarProdutos();
        homePage.adicionar_produtos();
        homePage.clicar_no_carrinho();
        cartPage.validar_titulo();
        cartPage.validar_produtos_cart();
        cartPage.clicar_checkout();
        checkoutStepOnePage.preencher_formulario("Sachimuco" , "Filipe" , "5768");
        checkoutStepTwoPage.confirmar_dados();
        checkoutStepTwoPage.clicar_em_finish();
        checkoutCompletePage.validar_mensagem();
        checkoutCompletePage.voltar_na_homepage();
        homePage.logout();
    }
}
