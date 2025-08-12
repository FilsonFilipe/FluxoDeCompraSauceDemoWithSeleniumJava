package Compra;
import Base.BaseTest;
import org.example.Pages.HomePage;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {
    @Test
    public void addProdutoTest() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        homePage.validarProdutos();
        homePage.adicionar_produtos();
    }
    @Test
    public void logout() throws InterruptedException {
        HomePage homePage = new HomePage(driver);
        homePage.logout();
    }
}
