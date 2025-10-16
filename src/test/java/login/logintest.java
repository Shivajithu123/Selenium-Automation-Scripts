/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package login;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
/**
 *
 * @author HP
 */
public class logintest {
    @Test
    public void testNoSuchElementException() {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://practicetestautomation.com/practice-test-exceptions/");
            driver.manage().window().maximize();

            // Click the "Add" button to add a row
            WebElement addButton = driver.findElement(By.id("add_btn"));
            addButton.click();

            // Instead of immediately finding the new row, wait for it
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement row2 = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@id='row2']/input"))
            );

            // Verify the row appeared
            Assertions.assertTrue(row2.isDisplayed(), "Row2 was not displayed after clicking Add");

            System.out.println("✅ Test Case 1 passed: NoSuchElementException avoided by waiting.");

        } catch (NoSuchElementException e) {
            System.out.println("❌ Test Case 1 failed: NoSuchElementException occurred.");
        } finally {
            driver.quit();
        }
    }
}

