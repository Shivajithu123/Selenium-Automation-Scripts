/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seleniumlogin;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.Keys;
//import org.openqa.selenium.interactions.Actions;


/**
 *
 * @author HP
 */
public class youtubeauto {
    public static void main(String[] args){
        WebDriverManager.chromedriver().setup();
        WebDriver driver=new ChromeDriver();
        driver.get("https://www.youtube.com");
        driver.manage().window().maximize();
        //Actions actions=new Actions(driver);
        //System.out.println(driver.getTitle());
        WebElement SearchBox=driver.findElement(By.name("search_query"));
        SearchBox.sendKeys("selenium");
        SearchBox.sendKeys(Keys.RETURN); //used to press enter
        try {
            Thread.sleep(3000);
        } catch (InterruptedException ex) {
            System.getLogger(youtubeauto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        //actions.moveToElement(driver.findElement(By.className("ytCoreImageHost ytCoreImageFillParentHeight ytCoreImageFillParentWidth ytCoreImageContentModeScaleAspectFill ytCoreImageLoaded")));
        //try {
           //     Thread.sleep(1000);
           // } 
        //catch (InterruptedException e) {
                   // e.printStackTrace();
           // }
       // actions.click();
       WebElement videom=driver.findElement(By.xpath("//ytd-video-renderer[1]//a[@id='thumbnail']"));
       videom.click();
  
        //String vm=driver.findElement(By.xpath("//button[@aria-label='View 3 comments']//div[@class='yt-spec-touch-feedback-shape__fill']")).getText();
        //System.out.println(vm);
    
    
    }
}
