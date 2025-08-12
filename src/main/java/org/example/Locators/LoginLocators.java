package org.example.Locators;

import org.example.Drivers.SeleniumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginLocators  {
    @FindBy(className = "login_logo")
    public WebElement loginTitle;
    @FindBy(id="user-name")
    public WebElement username;
    @FindBy(id="password")
    public WebElement password;
    @FindBy(id="login-button")
    public  WebElement loginButton;
}
