package HiddenDivisionPopUp;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

public class NotificationPopUps {
	public static void main(String[] args) {
		// disable notification
//		WebDriver driver = new ChromeDriver(new ChromeOptions().addArguments("--disable-notifications"));
		//incognito
//		WebDriver driver = new ChromeDriver(new ChromeOptions().addArguments("--incognito"));
		//headless we cant see Operation
//		WebDriver driver = new ChromeDriver(new ChromeOptions().addArguments("--headless"));
		
		WebDriver driver = new ChromeDriver(new ChromeOptions().addArguments("--headless"));
		driver.manage().window().maximize();
		driver.get("https://www.irctc.co.in/nget/train-search");
	}
}
