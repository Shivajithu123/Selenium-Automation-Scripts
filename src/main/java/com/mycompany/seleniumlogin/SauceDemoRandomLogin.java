/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.seleniumlogin;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;

/**
 *
 * @author HP
 */
public class SauceDemoRandomLogin {
    public static void main(String[] args) throws InterruptedException{
     WebDriverManager.chromedriver().setup();
    WebDriver driver=new ChromeDriver();
    driver.get("https://www.saucedemo.com");
    Random random=new Random();
    WebElement usernamefield=driver.findElement(By.id("user-name"));
    WebElement passwordfield=driver.findElement(By.id("password"));
    for(int i=0;i<10;i++){
    String randUser="user"+ random.nextInt(10);
    String randPass="user"+ random.nextInt(10);
    usernamefield.clear();
    passwordfield.clear();
    usernamefield.sendKeys(randUser);
    passwordfield.sendKeys(randPass);
    driver.findElement(By.id("login-button")).click();
    Thread.sleep(2000);
    String currentUrl=driver.getCurrentUrl();
    if(currentUrl.contains("inventory.html")){
    System.out.println("✅ Login succeeded unexpectedly (with random creds) — check test logic.");
    }
    else{
    System.out.println("❌ Login failed (expected) for user:"+randUser);
    }
    }
    driver.quit();
    }
    
}
