package example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Ejercicio21112026 {

    void  main(String[] args){

            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            driver.navigate().to("https://www.saucedemo.com/");
            //driver.get("https://www.saucedemo.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(By.id("user-name")));

            //WebElement element = driver.findElement(By.id("user-name"));
            element.sendKeys("standard_user");

            WebElement pass = driver.findElement(By.id("password"));
            pass.sendKeys("secret_sauce");

            WebElement butt = driver.findElement(By.id("login-button"));
            butt.click();

            var listaProd = driver.findElements(By.className("inventory_item"));

           // var artAdded = 0;

            for(int i = 0; i < listaProd.size(); i++){
                var prenda = listaProd.get(i);
                var nombrePrenda = prenda.findElement(By.className("inventory_item_name")).getText();
                var costoPrendaText = prenda.findElement(By.className("inventory_item_price")).getText();

                //double es parapasar de string a numero con decimal - replace es para quitar el signo de pesos y dejar solo la cnatidad
                var costoPrendaNum = Double.parseDouble(costoPrendaText.replace("$",""));

                if (costoPrendaNum<20){
                    prenda.findElement(By.tagName("button")).click();
                    System.out.println((i+1) + ".- El articulo: " + nombrePrenda + " tiene un costo de $"+costoPrendaNum + " - ha sido agregado a su carrito");
                 //   artAdded++;
                } else {
                    System.out.println((i+1) + ".- El articulo: " + nombrePrenda + " tiene un costo de $"+costoPrendaNum + " X esta fuera del presupuesto");
                }

            }

           // System.out.println("El total de articulos agregados al carrito son: "+artAdded);

            var carrito = driver.findElement(By.className("shopping_cart_container")).getText();
            System.out.println("El total de articulos agregados al carrito son: "+carrito);

            driver.quit();


            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            driver.quit();

    }
}
