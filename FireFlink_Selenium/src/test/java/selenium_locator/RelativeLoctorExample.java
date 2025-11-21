package selenium_locator;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;

public class RelativeLoctorExample {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		WebElement reff = driver.findElement(By.id("small-searchterms"));
		Thread.sleep(4000);
		driver.findElement(RelativeLocator.with(By.tagName("input")).toRightOf(reff)).click();
	}
}
