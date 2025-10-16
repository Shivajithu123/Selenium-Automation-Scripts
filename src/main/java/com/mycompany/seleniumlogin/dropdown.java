/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seleniumlogin;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/**
 *
 * @author HP
 */
public class dropdown {
    void drop(){
        
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/dropdown");
        WebElement newd=driver.findElement(By.id("dropdown"));
        newd.click();
        Select select = new Select(newd);
        //select.selectByVisibleText("Option 1");
        select.selectByIndex(2);
        System.out.println("Selected: " + select.getFirstSelectedOption().getText());
        driver.quit();
    }
        public static void main(String[] args)
        {
        dropdown mg=new dropdown();
        mg.drop();
        }
}
