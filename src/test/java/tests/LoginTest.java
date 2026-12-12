package tests;

import com.automation.app.HomePage;
import com.automation.app.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.logging.Logger;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class LoginTest extends BaseTest {

    @Test
    public void loginExitoso(){
        Logger.getAnonymousLogger().info("\n inicio del caso");
        Logger.getAnonymousLogger().info("\n inicio del caso");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPasswor("secret_sauce");
        loginPage.clickButton();

        HomePage homePage = new HomePage(driver);
        assertThat("Login Exitoso",homePage.getTextItem(), equalTo("Sauce Labs Backpack"));
        Logger.getAnonymousLogger().info("\n Caso exitoso");

    }

    @Test
    public void loginExitoso2(){
        Logger.getAnonymousLogger().info("\n inicio del caso");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPasswor("secret_sauce");
        loginPage.clickButton();

        Logger.getAnonymousLogger().info("\n fin del caso");

    }
}
