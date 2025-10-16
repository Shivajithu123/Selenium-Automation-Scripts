/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package playwright;
import com.microsoft.playwright.*;
import java.nio.file.Paths;
/**
 *
 * @author HP
 */
public class PdfExample {
    void makePdf(){
        try(Playwright playwright=Playwright.create()){
            Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            Page page=browser.newPage();
            page.navigate("https://www.saucedemo.com/");
            page.pdf(new Page.PdfOptions().setPath(Paths.get("example.pdf")).setFormat("A4"));
            browser.close();
            
        }
    }
    public static void main(String[] args){
        PdfExample p=new PdfExample();
        p.makePdf();
        
    }
}
