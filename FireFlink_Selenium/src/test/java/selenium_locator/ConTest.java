package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class ConTest {
	static String bag = "Sauce Labs Bike Light";
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://www.saucedemo.com/");
		Actions act = new Actions(driver);
		act.sendKeys(driver.findElement(By.id("user-name")),"standard_user",Keys.TAB,"secret_sauce",Keys.ENTER).perform();
		act.click(driver.findElement(By.xpath("//div[.='"+bag+"']"))).perform();
//		Thread.sleep(2000);
		act.click(driver.findElement(By.xpath("//button[.='Add to cart']"))).perform();
		
	}
}
