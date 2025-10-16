/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package playwright;
import com.microsoft.playwright.*;

/**
 *
 * @author HP
 */
public class GoogleSearchExample {
    void search(){
        try(Playwright playwright=Playwright.create()){
            Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            Page page=browser.newPage();
            page.navigate("https://www.google.com");
            page.fill("input[name='q']","PlayWright Java");
            page.keyboard().press("Enter");
            page.waitForSelector("h3");
            String firstResult=page.textContent("h3");
            System.out.println("firstResult:"+firstResult);
            browser.close();
        }
    }
    public static void main(String[] args){
        GoogleSearchExample b=new GoogleSearchExample();
        b.search();
    }
}
