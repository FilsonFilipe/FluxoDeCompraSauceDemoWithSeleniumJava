package Compra;

import Base.BaseTest;
import org.example.Pages.CartPage;
import org.example.Pages.HomePage;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {
    @Test
    public void validarProdutosNaCart() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);
        homePage.clicar_no_carrinho();
        cartPage.validar_titulo();
        cartPage.validar_produtos_cart();
    }
}
