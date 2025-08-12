package Compra;

import Base.BaseTest;
import org.example.Locators.CheckoutStepOneLocators;
import org.example.Pages.CheckoutStepTwoPage;
import org.example.Utils.SeleniumUtils;
import org.testng.annotations.Test;

public class CheckoutStepTwoTest extends BaseTest {
    @Test
    public void validarTitulo(){
        CheckoutStepOneLocators checkoutLocators = new CheckoutStepOneLocators();
        CheckoutStepTwoPage checkoutStepTwoPage = new CheckoutStepTwoPage(driver);
        SeleniumUtils.esperar_elementos(driver, checkoutLocators.continuar);
        checkoutStepTwoPage.confirmar_dados();
    }
}
