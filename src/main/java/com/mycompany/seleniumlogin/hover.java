/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seleniumlogin;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import java.util.List;
//import org.openqa.selenium.support.ui.Select;
/**
 *
 * @author HP
 */
public class hover {
    /*void hov(){ //method  to hover all the three profiles and print the details on the last hover as that will only be visible after all the hovers made
    WebDriverManager.chromedriver().setup();
    WebDriver driver=new ChromeDriver();
    driver.get("https://the-internet.herokuapp.com/hovers");
    Actions actions =new Actions(driver);
   
    WebElement hov1=driver.findElement(By.xpath("//div[@class='example']//div[1]//img[1]"));
    WebElement hov2=driver.findElement(By.xpath("//div[@class='row']//div[2]//img[1]"));
    WebElement hov3=driver.findElement(By.xpath("//div[3]//img[1]"));
    actions.moveToElement(hov1).perform();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(hover.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    actions.moveToElement(hov2).perform();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(hover.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    actions.moveToElement(hov3).perform();
       try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(hover.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
      
    
    List<WebElement> captions =driver.findElements(By.className("figcaption"));
    for(int i=0;i<captions.size();i++){
        System.out.println("Caption" +(i+1)+":"+captions.get(i).getText());
    }
    
    driver.quit();
    }
    */
    void hov1(){
    WebDriverManager.chromedriver().setup();
    WebDriver driver=new ChromeDriver();
    driver.get("https://the-internet.herokuapp.com/hovers");
    Actions actions =new Actions(driver);
    List<WebElement> profiles=driver.findElements(By.cssSelector(".figure"));
    for(int i=0;i<profiles.size();i++){
    WebElement profile=profiles.get(i).findElement(By.tagName("img"));
    actions.moveToElement(profile).perform();
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
            System.getLogger(hover.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    
    WebElement caption=profiles.get(i).findElement(By.className("figcaption"));
    System.out.println("Caption "+(i+1)+": "+caption.getText());
    }
    driver.quit();
}
   

    public static void main(String[] args){
        hover obj=new hover();
        //obj.hov();
        obj.hov1();
    }
}    

