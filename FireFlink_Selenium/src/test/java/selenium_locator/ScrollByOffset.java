package selenium_locator;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollByOffset {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.edgedriver();
		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://makemytrip.com");
		Actions act = new Actions(driver);
		Thread.sleep(3000);
		act.moveByOffset(10, 10).click().perform();
	}

}
