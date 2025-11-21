package selenium_locator;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollByAmount {

	public static void main(String[] args) throws InterruptedException {
		WebDriverManager.edgedriver();
		WebDriver driver = new EdgeDriver();
		driver.get("https://demoqa.com/tool-tips");
		Actions act = new Actions(driver);
		for (int i = 1; i <= 1000; i++) {
			act.scrollByAmount(0, i).perform();
			Thread.sleep(1);
		}
	}

}
