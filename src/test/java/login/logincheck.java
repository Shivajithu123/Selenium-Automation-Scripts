/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package login;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;

/**
 *
 * @author HP
 */
public class logincheck {
    @Test
    void testLoginPageTitle() {
        
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try{
        String homepage = "https://practicetestautomation.com/practice-test-login/";
        driver.get(homepage);

        System.out.println("Title is: " + driver.getTitle());

        // Enter username and password
        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
     
        driver.findElement(By.id("login-button")).click();

     
        String currentUrl = driver.getCurrentUrl();
       
        Assertions.assertTrue(!currentUrl.endsWith("inventory.html"), "Login failed! URL did not change.");
        }
        catch(Exception e){
        System.out.println(e);
        }
        finally{
                  driver.quit();
    }
    }

}
