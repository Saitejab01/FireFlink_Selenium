package practice;
import java.awt.AWTException;
import java.awt.Robot;
import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;

public class BrowserWithExtensionAndGoogleReCaptcha {

    public static void main(String[] args) throws FindFailed, InterruptedException, AWTException {
        ChromeOptions ch=new ChromeOptions();
        ch.setBrowserVersion("128");
        File f=new File("C:\\Users\\User\\Downloads\\Buster-Captcha.crx");
        ch.addExtensions(f);
        WebDriver driver=new ChromeDriver(ch);
        driver.manage().window().maximize();
        driver.get("https://www.google.com/recaptcha/api2/demo?utm_source=chatgpt.com");
        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@title,'reCAPTCHA')]")));
        driver.findElement(By.xpath("//label[contains(.,'not a robot')]")).click();
        Thread.sleep(2000);
        Actions act = new Actions(driver);
        Thread.sleep(2000);
//        act.sendKeys(Keys.TAB,Keys.ENTER).perform();
        driver.switchTo().parentFrame();
        driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@title='recaptcha challenge expires in two minutes']")));
        Thread.sleep(2000);
        driver.findElement(By.xpath("//div[@tabindex='2']")).click();
//        Thread.sleep(5000);
//        act.click(driver.findElement(By.id("recaptcha-demo-submit"))).perform();
    }

}