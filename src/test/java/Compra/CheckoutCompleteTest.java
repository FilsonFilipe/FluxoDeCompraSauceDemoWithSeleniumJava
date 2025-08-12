package Compra;

import Base.BaseTest;
import org.example.Pages.CheckoutCompletePage;
import org.example.Pages.CheckoutStepTwoPage;
import org.testng.annotations.Test;

public class CheckoutCompleteTest extends BaseTest {
    @Test
    public void validarMensagemDeSuceso() throws InterruptedException {
        CheckoutStepTwoPage checkoutStepTwoPage = new CheckoutStepTwoPage(driver);
        CheckoutCompletePage checkoutCompletePage = new CheckoutCompletePage(driver);
        checkoutStepTwoPage.clicar_em_finish();
        checkoutCompletePage.validar_mensagem();
    }
}
