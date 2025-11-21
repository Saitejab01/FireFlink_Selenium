package programElements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
public class LaunchChromeBrowserWithProfile {
	  public static void main(String[] args) {
	        ChromeOptions options = new ChromeOptions();
	        String userProfile = "C:\\Users\\User\\Desktop\\TestChromeProfile";
	        options.addArguments("user-data-dir=" + userProfile);
	        WebDriver driver = new ChromeDriver(options);
	    }
}
