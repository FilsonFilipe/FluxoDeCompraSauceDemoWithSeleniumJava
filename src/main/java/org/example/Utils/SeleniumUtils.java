package org.example.Utils;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SeleniumUtils {

    public static void scroll_element(WebDriver driver , String element){
        WebElement elemento = driver.findElement(By.id(element));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", elemento);
    }
    public static void esperar_elementos(WebDriver driver , WebElement elemento){
        //Criar uma espera explícita de até 60 segundos
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        // 2. Esperar até que o elemento esteja visível e clicável
        // Apenas depois que essa condição for verdadeira, o Selenium tentará clicar.
        wait.until(ExpectedConditions.elementToBeClickable(elemento)).click();
    }
    public static void lidarComAlertAleatorio(WebDriver driver) {
        try {
            // Espera até 5 segundos para que um alerta esteja presente
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
            Alert alert = wait.until(ExpectedConditions.alertIsPresent());

            if (alert != null) {
                System.out.println("Alerta inesperado encontrado. Aceitando...");
                alert.accept();
            }

        } catch (org.openqa.selenium.TimeoutException e) {
            // Nenhum alerta apareceu dentro do tempo de espera, o que é o comportamento esperado.
            System.out.println("Nenhum alerta inesperado apareceu. Continuando...");
        }
    }
}
