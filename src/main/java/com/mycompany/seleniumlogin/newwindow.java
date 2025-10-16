/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seleniumlogin;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
/**
 *
 * @author HP
 */
public class newwindow {
    
    public static void main(String[] args){
            WebDriverManager.chromedriver().setup();
            WebDriver driver=new ChromeDriver();
            driver.get("https://the-internet.herokuapp.com/windows");
            driver.manage().window().fullscreen();
            WebElement c=driver.findElement(By.xpath("//a[normalize-space()='Click Here']"));
            c.click();
        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {
            System.getLogger(newwindow.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
           System.out.println("the title of the new window opened is"+driver.getTitle());
           System.out.println("the url of the new window opened is"+driver.getCurrentUrl());
            driver.quit();
    }
}
