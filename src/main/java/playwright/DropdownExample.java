/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package playwright;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;
/**
 *
 * @author HP
 */
public class DropdownExample {
    void checkDropDown()
{
try (Playwright playwright = Playwright.create(); Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false))) {
Page page = browser.newPage();
//page.navigate("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select");
  page.navigate(
                "https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select",
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED)
            );
page.frameLocator("iframe#iframeResult").locator("select").waitFor();

System.out.println("Dropdown option selected!");
}
catch(Exception TimeoutError){
System.out.println(TimeoutError);}
}
    public static void main(String[] args){
    DropdownExample obj=new DropdownExample();
obj.checkDropDown();
    }
}

