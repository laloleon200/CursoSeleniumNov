package tests;

import com.automation.app.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import java.util.logging.Logger;

public abstract class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup(){

        Logger.getAnonymousLogger().info("\n navegando hacia la pagina");
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        Logger.getAnonymousLogger().info("\n Ingresó a la pagian");

    }

    @AfterMethod
    public void TearDown(){
        if (driver != null){
            driver.quit();
            Logger.getAnonymousLogger().info("\n Cerrando navegdor");
        }


    }
}
