/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package playwright;
import com.microsoft.playwright.*;
import java.util.List;
/**
 *
 * @author HP
 */
public class HoverExample {
    public void hov() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false) // set true if you want headless
            );
            Page page = browser.newPage();
            page.navigate("https://the-internet.herokuapp.com/hovers");

            // Locate all profile elements
            List<ElementHandle> profiles = page.querySelectorAll(".figure");

            for (int i = 0; i < profiles.size(); i++) {
                ElementHandle profile = profiles.get(i).querySelector("img");

                // Hover over the profile
                profile.hover();
                page.waitForTimeout(1000); // similar to Thread.sleep()

                // Get caption text
                ElementHandle caption = profiles.get(i).querySelector(".figcaption");
                if (caption != null) {
                    System.out.println("Caption " + (i + 1) + ": " + caption.innerText());
                }
            }

            browser.close();
        }
    }

    public static void main(String[] args) {
        HoverExample obj = new HoverExample();
        obj.hov();
    }
}

