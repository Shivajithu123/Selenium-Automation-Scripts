/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.seleniumlogin;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Seleniumlearning {

    
void callDriver() {
WebDriverManager.chromedriver().setup();
WebDriver driver;
    driver = new ChromeDriver();
driver.get("https://www.google.com");
System.out.println("Page Title: " + driver.getTitle());
driver.quit();
}
    public static void main(String[] args) {
       
        Seleniumlearning m=new Seleniumlearning();
        m.callDriver();
    }
}
