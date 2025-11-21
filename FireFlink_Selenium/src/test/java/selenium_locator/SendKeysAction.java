package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SendKeysAction {
	public static void main(String[] args) {
		WebDriverManager.edgedriver();
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.saucedemo.com/");
		Actions act = new Actions(driver);
		WebElement un = driver.findElement(By.id("user-name"));
		act.keyDown(Keys.SHIFT).sendKeys(un,"saiteja").keyUp(Keys.SHIFT).perform();
		System.out.println(act.getActionDuration().toMillis());
	}
}
