package org.example.Drivers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import java.util.HashMap;
import java.util.Map;

public class SeleniumDriver {

    public static WebDriver webDriver() {
        //Configuração Inicial do Driver
        ChromeOptions options = new ChromeOptions();
        // Desabilitar notificações do navegador
        options.addArguments("--disable-notifications");

        // Desabilitar o pop-up de salvar senha
        options.addArguments("--disable-save-password-bubble");

        // Desabilitar o gerenciador de senhas do Chrome
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        options.setExperimentalOption("prefs", prefs);

        // Criar o driver com as opções definidas
        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        return driver;
    }
}
