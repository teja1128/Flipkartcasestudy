package utils;

import java.util.Set;
import org.openqa.selenium.WebDriver;

public class WindowUtils {

    public static void switchToNewWindow(WebDriver driver) {

        Set<String> windows = driver.getWindowHandles();

        for (String win : windows) {
            driver.switchTo().window(win);
        }

        System.out.println("✅ Switched to new window/tab");
    }
}
