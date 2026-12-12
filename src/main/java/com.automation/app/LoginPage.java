package com.automation.app;

import org.openqa.selenium.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage{

    private final By inputUserName = By.id("user-name");
    private final By inputPassword = By.id("password");
    private final By buttonLogin = By.id("login-button");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username){
        writeInput(inputUserName, username);
    }
    public void enterPasswor(String password){
        writeInput(inputPassword, password);
    }
    public void clickButton(){click(buttonLogin);  }

    public void loggin(String user, String pass){
        writeInput(inputUserName, user);
        writeInput(inputPassword, pass);
        click(buttonLogin);
    }
}
