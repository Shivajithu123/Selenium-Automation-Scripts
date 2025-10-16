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
public class logincheck2 {
    void check2(){
        try(Playwright playwright=Playwright.create()){
            Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
          Page page=browser.newPage();
          page.navigate("http://127.0.0.1:5000/Login");
          page.locator("input[id='uname']").fill("shiva");
          page.locator("input[id='passwd']").fill("Shivadath@2003");
          String oldURL = page.url();
           page.locator("input[type='submit']").click();
           page.waitForTimeout(3000);
        
        if (!page.url().equals(oldURL)) {
                System.out.println("Login successful");
            } else {
                System.out.println("Login unsuccessful");
            }
        
    }
    }
    public static void main(String[] args){
        logincheck2 hj=new logincheck2();
        hj.check2();
    }
    
    
}
