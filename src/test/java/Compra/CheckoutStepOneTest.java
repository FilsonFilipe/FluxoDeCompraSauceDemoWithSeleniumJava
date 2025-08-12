package Compra;

import Base.BaseTest;
import org.example.Pages.CartPage;
import org.example.Pages.CheckoutStepOnePage;
import org.testng.annotations.Test;

public class CheckoutStepOneTest extends BaseTest {
    @Test
    public void preencherFormulario() throws InterruptedException {
        CartPage cartPage = new CartPage(driver);
        CheckoutStepOnePage checkoutStepOnePage = new CheckoutStepOnePage(driver);
        cartPage.clicar_checkout();
        checkoutStepOnePage.preencher_formulario("Sachimuco" , "Filipe" , "5768");
    }
}
