package seleniumCaptchaAutomation;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.sikuli.script.FindFailed;
import org.sikuli.script.Pattern;
import org.sikuli.script.Screen;

public class GoogleReCaptcha {
	public static void main(String[] args) throws FindFailed {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\User\\OneDrive\\Desktop\\chrome-win64\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        String extensionPath = "C:\\Users\\User\\Downloads\\Buster-Captcha.crx";
        options.addExtensions(new File(extensionPath));
        options.setBinary("C:\\Users\\User\\Desktop\\chrome.exe");  
        WebDriver driver = new ChromeDriver(options);

	}
}
