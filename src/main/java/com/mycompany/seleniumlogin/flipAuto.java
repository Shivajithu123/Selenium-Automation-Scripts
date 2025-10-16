/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.seleniumlogin;

/**
 *
 * @author HP
 */

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.Set;

/**
 *
 * @author HP
 */
public class flipAuto {

    public static void main(String[] args) throws InterruptedException {

        // Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.get("https://www.flipkart.com");
        driver.manage().window().maximize();

        // Close the login popup if present
        try {
            WebElement closePopup = driver.findElement(By.xpath("//button[contains(text(),'✕')]"));
            closePopup.click();
        } catch (Exception e) {
            System.out.println("No popup found");
        }

        // Search for iPhone 15
        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("iphone 15");
        searchBox.submit();
        Thread.sleep(3000); // Wait for results to load

        // Store main window handle
        String mainPage = driver.getWindowHandle();
        System.out.println("Main page = " + mainPage);

        // Click on first product (adjust if Flipkart changes DOM)
        WebElement firstProduct = driver.findElement(By.xpath("(//div[contains(text(),'iPhone 15')])[1]"));
        firstProduct.click();

        // Switch to new tab
        Set<String> allPages = driver.getWindowHandles();
        for (String page : allPages) {
            if (!page.equals(mainPage)) {
                driver.switchTo().window(page);
                break;
            }
        }
        System.out.println("New Page URL: " + driver.getCurrentUrl());

        // Get product details (class name might change)
        List<WebElement> products = driver.findElements(By.className("VU-ZEz"));
        System.out.println("Found " + products.size() + " elements");
        for (WebElement product : products) {
            System.out.println(product.getText());
        }

        // Add to cart (update XPath if needed)
        try {
            driver.findElement(By.xpath("//button[contains(text(),'Add to cart')]")).click();
            System.out.println("Product added to cart!");
        } catch (Exception e) {
            System.out.println("Add to cart button not found.");
        }

        driver.quit();
    }
}
