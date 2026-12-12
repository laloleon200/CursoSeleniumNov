package example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {

   /*    public static void main(String[] args) { //****************************************************anterior
        System.out.println("Hola mundo");
    }    */

    void  main(){//***************************************************actual

        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://www.saucedemo.com/");
        //driver.get("https://www.saucedemo.com/");


        WebElement element = driver.findElement(By.id("user-name"));
        element.sendKeys("standard_user");

        WebElement pass = driver.findElement(By.id("password"));
        pass.sendKeys("secret_sauce");

        WebElement butt = driver.findElement(By.id("login-button"));
        butt.click();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        driver.quit();
    }
}
