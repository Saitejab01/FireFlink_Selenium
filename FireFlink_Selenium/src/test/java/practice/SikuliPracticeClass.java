package practice;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;

public class SikuliPracticeClass {
    public static void main(String[] args) throws InterruptedException, FindFailed {
        WebDriver driver = new ChromeDriver();
        driver.get("https://shoppersstack.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        Screen scr = new Screen();
            Pattern loginBtn = new Pattern("C:\\Users\\User\\Desktop\\imgs\\login button.PNG");
            Pattern email = new Pattern("C:\\Users\\User\\Desktop\\imgs\\EmailTF.PNG");
            Pattern password = new Pattern("C:\\Users\\User\\Desktop\\imgs\\PasswordTF.PNG");
            Pattern loginIntoApp = new Pattern("C:\\Users\\User\\Desktop\\imgs\\LoginIntoApp.PNG");
            scr.wait(loginBtn, 10);
            scr.click(loginBtn);
            scr.type(email, "saitejab01@gmail.com");
            scr.type(password, "Password@123");
            scr.click(loginIntoApp);
            driver.quit();
    }
}
